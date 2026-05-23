package com.example.myapplication.domain.model

data class Client(
    val username: String,
    val isOnline: Boolean,
    val protocol: String,
    val expiresAt: Long?,
    val peersCount: Int
)