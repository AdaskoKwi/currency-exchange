package com.example.currencyexhange.services.response

data class ApiResponse(
    val table: String,
    val no: String,
    val effectiveDate: String,
    val rates: List<ExchangeRate>
)
