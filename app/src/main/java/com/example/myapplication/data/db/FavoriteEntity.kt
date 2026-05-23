package com.example.myapplication.data.db

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "favorites")
data class FavoriteEntity(
    @PrimaryKey val username: String,
    val isOnline: Boolean,
    val protocol: String,
    val expiresAt: Long?,
    val peersCount: Int
)