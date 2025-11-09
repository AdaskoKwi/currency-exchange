package com.example.currencyexhange.services

import com.example.currencyexhange.services.response.ApiResponse
import retrofit2.http.GET

interface ApiService {
    @GET("exchangerates/tables/A")
    suspend fun getExchangeRates(): List<ApiResponse>
}