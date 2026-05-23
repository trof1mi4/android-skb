package com.example.myapplication.ui.list

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.myapplication.domain.usecase.GetClientsUseCase

class ClientListViewModelFactory : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        val useCase = GetClientsUseCase()
        @Suppress("UNCHECKED_CAST")
        return ClientListViewModel(useCase) as T
    }
}