package com.example.myapplication.data.api

import com.example.myapplication.data.model.ClientListResponse
import retrofit2.http.GET
import retrofit2.http.Query

interface VpnApiService {

    @GET("clients")
    suspend fun getClients(
        @Query("search") search: String? = null
    ): ClientListResponse
}