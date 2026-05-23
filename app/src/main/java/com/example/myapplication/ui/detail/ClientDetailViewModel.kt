package com.example.myapplication.ui.detail

import androidx.lifecycle.*
import com.example.myapplication.data.db.FavoriteDao
import com.example.myapplication.data.db.FavoriteEntity
import com.example.myapplication.data.repository.NoInternetException
import com.example.myapplication.domain.model.Client
import com.example.myapplication.domain.usecase.GetClientsUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

sealed class ClientDetailUiState {
    object Loading : ClientDetailUiState()
    data class Success(val client: Client) : ClientDetailUiState()
    data class Error(val message: String) : ClientDetailUiState()
}

@HiltViewModel
class ClientDetailViewModel @Inject constructor(
    private val getClientsUseCase: GetClientsUseCase,
    private val favoriteDao: FavoriteDao
) : ViewModel() {

    private val _uiState = MutableLiveData<ClientDetailUiState>()
    val uiState: LiveData<ClientDetailUiState> = _uiState

    private val _isFavorite = MutableLiveData<Boolean>(false)
    val isFavorite: LiveData<Boolean> = _isFavorite

    private var currentClient: Client? = null

    fun loadClient(username: String) {
        _uiState.value = ClientDetailUiState.Loading
        viewModelScope.launch {
            val result = getClientsUseCase(search = username)
            result.fold(
                onSuccess = { clients ->
                    val client = clients.firstOrNull { it.username == username }
                    if (client != null) {
                        currentClient = client
                        _uiState.value = ClientDetailUiState.Success(client)
                        _isFavorite.value = favoriteDao.isFavorite(username)
                    } else {
                        _uiState.value = ClientDetailUiState.Error("Клиент не найден")
                    }
                },
                onFailure = { error ->
                    _uiState.value = if (error is NoInternetException)
                        ClientDetailUiState.Error("Нет подключения к интернету")
                    else
                        ClientDetailUiState.Error(error.message ?: "Ошибка")
                }
            )
        }
    }

    fun toggleFavorite() {
        val client = currentClient ?: return
        viewModelScope.launch {
            if (_isFavorite.value == true) {
                favoriteDao.delete(FavoriteEntity(
                    username   = client.username,
                    isOnline   = client.isOnline,
                    protocol   = client.protocol,
                    expiresAt  = client.expiresAt,
                    peersCount = client.peersCount
                ))
                _isFavorite.value = false
            } else {
                favoriteDao.insert(FavoriteEntity(
                    username   = client.username,
                    isOnline   = client.isOnline,
                    protocol   = client.protocol,
                    expiresAt  = client.expiresAt,
                    peersCount = client.peersCount
                ))
                _isFavorite.value = true
            }
        }
    }
}