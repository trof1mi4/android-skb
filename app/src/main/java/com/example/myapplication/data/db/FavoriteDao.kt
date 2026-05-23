package com.example.myapplication.data.db

import androidx.room.*
import kotlinx.coroutines.flow.Flow

@Dao
interface FavoriteDao {

    @Query("SELECT * FROM favorites ORDER BY username ASC")
    fun getAllFavorites(): Flow<List<FavoriteEntity>>

    @Query("SELECT username FROM favorites")
    fun getAllUsernames(): Flow<List<String>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(entity: FavoriteEntity)

    @Delete
    suspend fun delete(entity: FavoriteEntity)

    @Query("SELECT EXISTS(SELECT 1 FROM favorites WHERE username = :username)")
    suspend fun isFavorite(username: String): Boolean
}