package com.example.myapplication.ui.list

import androidx.lifecycle.*
import com.example.myapplication.cache.FilterBadgeCache
import com.example.myapplication.data.preferences.FilterPreferences
import com.example.myapplication.data.preferences.FilterSettings
import com.example.myapplication.data.repository.NoInternetException
import com.example.myapplication.domain.model.Client
import com.example.myapplication.domain.usecase.GetClientsUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import javax.inject.Inject

sealed class UiState {
    object Loading : UiState()
    object NoInternet : UiState()
    data class Success(val clients: List<Client>, val total: Int) : UiState()
    data class Error(val message: String) : UiState()
}

@HiltViewModel
class ClientListViewModel @Inject constructor(
    private val getClientsUseCase: GetClientsUseCase,
    private val filterPreferences: FilterPreferences,
    private val badgeCache: FilterBadgeCache
) : ViewModel() {

    private val _uiState = MutableLiveData<UiState>()
    val uiState: LiveData<UiState> = _uiState

    private val _hasBadge = MutableLiveData<Boolean>(false)
    val hasBadge: LiveData<Boolean> = _hasBadge

    private val _searchQuery = MutableStateFlow<String?>(null)

    init {
        viewModelScope.launch {
            combine(
                filterPreferences.filterSettings,
                _searchQuery
            ) { filters, search ->
                Pair(filters, search)
            }.collect { (filters, search) ->
                val active = filters.onlineOnly || filters.expiresInDays != null || filters.noExpiry
                badgeCache.hasBadge = active
                _hasBadge.value = active

                fetchAndFilter(filters, search)
            }
        }
    }

    fun setSearch(query: String?) {
        _searchQuery.value = query?.takeIf { it.isNotBlank() }
    }

    private suspend fun fetchAndFilter(filters: FilterSettings, search: String?) {
        _uiState.value = UiState.Loading
        val result = getClientsUseCase()
        result.fold(
            onSuccess = { clients ->
                val filtered = applyFilters(clients, filters, search)
                _uiState.value = UiState.Success(filtered, filtered.size)
            },
            onFailure = { error ->
                _uiState.value = if (error is NoInternetException)
                    UiState.NoInternet
                else
                    UiState.Error(error.message ?: "Неизвестная ошибка")
            }
        )
    }

    fun retry() {
        viewModelScope.launch {
            val filters = filterPreferences.filterSettings.first()
            fetchAndFilter(filters, _searchQuery.value)
        }
    }

    private fun applyFilters(
        clients: List<Client>,
        f: FilterSettings,
        search: String? = null
    ): List<Client> {
        var result = clients

        if (!search.isNullOrBlank()) {
            result = result.filter { it.username.contains(search, ignoreCase = true) }
        }
        if (f.onlineOnly) {
            result = result.filter { it.isOnline }
        }
        if (f.noExpiry) {
            result = result.filter { it.expiresAt == null }
        } else if (f.expiresInDays != null) {
            val nowSeconds = System.currentTimeMillis() / 1000
            val limitSeconds = f.expiresInDays * 86400L
            result = result.filter { client ->
                client.expiresAt != null && (client.expiresAt - nowSeconds) < limitSeconds
            }
        }

        return result
    }
}