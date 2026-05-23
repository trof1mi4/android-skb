package com.example.myapplication.domain.usecase

import com.example.myapplication.data.repository.ClientRepository
import com.example.myapplication.domain.model.Client

class GetClientsUseCase(
    private val repository: ClientRepository = ClientRepository()
) {
    suspend operator fun invoke(search: String? = null): Result<List<Client>> {
        return repository.getClients(search)
    }
}