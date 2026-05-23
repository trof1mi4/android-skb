package com.example.myapplication.ui.list

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.myapplication.data.repository.NoInternetException
import com.example.myapplication.domain.model.Client
import com.example.myapplication.domain.usecase.GetClientsUseCase
import kotlinx.coroutines.launch

sealed class UiState {
    object Loading : UiState()
    object NoInternet : UiState()
    data class Success(val clients: List<Client>, val total: Int) : UiState()
    data class Error(val message: String) : UiState()
}

class ClientListViewModel(
    private val getClientsUseCase: GetClientsUseCase
) : ViewModel() {

    private val _uiState = MutableLiveData<UiState>()
    val uiState: LiveData<UiState> = _uiState

    init {
        loadClients()
    }

    fun loadClients(search: String? = null) {
        _uiState.value = UiState.Loading
        viewModelScope.launch {
            val result = getClientsUseCase(search)
            result.fold(
                onSuccess = { clients ->
                    _uiState.value = UiState.Success(clients, clients.size)
                },
                onFailure = { error ->
                    if (error is NoInternetException) {
                        _uiState.value = UiState.NoInternet
                    } else {
                        _uiState.value = UiState.Error(error.message ?: "Неизвестная ошибка")
                    }
                }
            )
        }
    }
}