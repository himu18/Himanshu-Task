package com.android.stocksapp.data.remote

import com.android.stocksapp.data.model.ApiResponse
import retrofit2.http.GET

interface ApiService {
    @GET("/")
    suspend fun fetchHoldings(): ApiResponse
}



