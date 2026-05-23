package com.example.myapplication.ui.detail

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.myapplication.domain.usecase.GetClientsUseCase

class ClientDetailViewModelFactory : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        val useCase = GetClientsUseCase()
        @Suppress("UNCHECKED_CAST")
        return ClientDetailViewModel(useCase) as T
    }
}