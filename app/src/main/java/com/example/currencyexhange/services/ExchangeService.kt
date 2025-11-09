package com.example.currencyexhange.services

import com.example.currencyexhange.services.response.ApiResponse
import com.example.currencyexhange.services.retrofit.RetrofitInstance

class ExchangeService() {
    suspend fun fetchExchangeRates(): List<ApiResponse> {
        return RetrofitInstance.api.getExchangeRates()
    }
}