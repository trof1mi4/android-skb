package com.example.myapplication.ui.detail

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.myapplication.data.repository.NoInternetException
import com.example.myapplication.domain.model.Client
import com.example.myapplication.domain.usecase.GetClientsUseCase
import kotlinx.coroutines.launch

sealed class ClientDetailUiState {
    object Loading : ClientDetailUiState()
    data class Success(val client: Client) : ClientDetailUiState()
    data class Error(val message: String) : ClientDetailUiState()
}

class ClientDetailViewModel(
    private val getClientsUseCase: GetClientsUseCase
) : ViewModel() {

    private val _uiState = MutableLiveData<ClientDetailUiState>()
    val uiState: LiveData<ClientDetailUiState> = _uiState

    fun loadClient(username: String) {
        _uiState.value = ClientDetailUiState.Loading
        viewModelScope.launch {
            val result = getClientsUseCase(search = username)
            result.fold(
                onSuccess = { clients ->
                    val client = clients.firstOrNull { it.username == username }
                    if (client != null) {
                        _uiState.value = ClientDetailUiState.Success(client)
                    } else {
                        _uiState.value = ClientDetailUiState.Error("Клиент не найден")
                    }
                },
                onFailure = { error ->
                    if (error is NoInternetException) {
                        _uiState.value = ClientDetailUiState.Error("Нет подключения к интернету")
                    } else {
                        _uiState.value = ClientDetailUiState.Error(error.message ?: "Ошибка")
                    }
                }
            )
        }
    }
}