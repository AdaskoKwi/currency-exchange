package com.example.currencyexhange.services.response

data class ExchangeRate(
    val currency: String,
    val code: String,
    val mid: Double
)
