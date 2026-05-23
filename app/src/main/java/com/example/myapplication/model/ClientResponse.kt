package com.example.myapplication.data.model

import com.google.gson.annotations.SerializedName

data class ClientListResponse(
    val total: Int,
    val items: List<ClientDto>
)

data class ClientDto(
    val username: String,
    val peers: List<PeerDto>
)

data class PeerDto(
    val id: String,
    val name: String,
    val status: String,
    @SerializedName("allowedIps") val allowedIps: List<String>,
    val lastHandshake: Long?,
    val traffic: TrafficDto?,
    val endpoint: String?,
    val online: Boolean,
    val expiresAt: Long?,
    val protocol: String
)

data class TrafficDto(
    val received: Long,
    val sent: Long
)