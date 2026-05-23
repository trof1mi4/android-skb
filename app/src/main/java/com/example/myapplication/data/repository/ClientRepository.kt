package com.example.myapplication.data.repository

import com.example.myapplication.data.api.ApiClient
import com.example.myapplication.domain.model.Client
import jakarta.inject.Inject
import java.net.SocketTimeoutException
import java.net.UnknownHostException

class ClientRepository @Inject constructor() {

    private val api = ApiClient.vpnApiService

    suspend fun getClients(search: String? = null): Result<List<Client>> {
        return try {
            val response = api.getClients(search)
            val clients = response.items.map { dto ->
                val firstPeer = dto.peers.firstOrNull()
                Client(
                    username = dto.username,
                    isOnline = dto.peers.any { it.online },
                    protocol = firstPeer?.protocol ?: "—",
                    expiresAt = firstPeer?.expiresAt,
                    peersCount = dto.peers.size
                )
            }
            Result.success(clients)
        } catch (e: UnknownHostException) {
            Result.failure(NoInternetException())
        } catch (e: SocketTimeoutException) {
            Result.failure(NoInternetException())
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}

class NoInternetException : Exception("Нет подключения к интернету")