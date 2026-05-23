package com.example.myapplication.domain.usecase

import com.example.myapplication.data.repository.ClientRepository
import com.example.myapplication.domain.model.Client
import javax.inject.Inject

class GetClientsUseCase @Inject constructor(
    private val repository: ClientRepository
) {
    suspend operator fun invoke(search: String? = null): Result<List<Client>> {
        return repository.getClients(search)
    }
}