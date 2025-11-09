package com.example.currencyexhange.view

import android.util.Log
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentWidth
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.example.currencyexhange.components.RotatingButton
import com.example.currencyexhange.services.ExchangeService
import com.example.currencyexhange.services.response.ExchangeRate

@Composable
fun MainAppView() {
    val exchangeService: ExchangeService = ExchangeService()

    var immutableRatesFromApi by remember { mutableStateOf<List<ExchangeRate>?>(null) }
    var plnRate = ExchangeRate("polski złoty", "PLN", 1.000)

    var isLoading by remember { mutableStateOf(true) }

    var exchangeValueUpper by remember { mutableStateOf("") }
    var exchangeValueLower by remember { mutableStateOf("") }

    var selectedCurrencyUpper by remember { mutableStateOf<ExchangeRate?>(null) }
    var selectedCurrencyLower by remember { mutableStateOf<ExchangeRate?>(null) }

    var expandedUpper by remember { mutableStateOf(false) }
    var expandedLower by remember { mutableStateOf(false) }

    var exchangeDirectionDown = remember { mutableStateOf(true) }

    LaunchedEffect(Unit) {
        try {
            immutableRatesFromApi = exchangeService.fetchExchangeRates().first().rates
            Log.d("EXCHANGERATEAPI", "Pobrano ${immutableRatesFromApi!!.size} walut")
        } catch (e: Exception) {
            immutableRatesFromApi = emptyList()
        } finally {
            isLoading = false
        }
    }
    LaunchedEffect(immutableRatesFromApi) {
        immutableRatesFromApi?.let { list ->
            if (list.isNotEmpty() && selectedCurrencyUpper == null) selectedCurrencyUpper =
                list.first()
            if (list.size > 1 && selectedCurrencyLower == null) selectedCurrencyLower = list.get(1)
        }
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                brush = Brush.verticalGradient(
                    colors = listOf(Color(0xFFAD0DE5), Color(0xFF5C0779))
                )
            ),
        contentAlignment = Alignment.Center
    ) {
        Card(
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White)
        ) {
            Box (
                modifier = Modifier.padding(12.dp),
                contentAlignment = Alignment.Center
            ) {
                if (isLoading) {
                    Text(text = "Loading exchange rates...")
                } else if (immutableRatesFromApi.isNullOrEmpty()) {
                    Text("No rates available")
                } else {
                    Column (
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        val safeRates = immutableRatesFromApi!!.toMutableList()
                        safeRates.add(plnRate)
                        selectedCurrencyUpper = safeRates.last()

                        Row (
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            OutlinedTextField(
                                value = exchangeValueUpper,
                                onValueChange = { exchangeValueUpper = it},
                                modifier = Modifier
                                    .width(200.dp)
                                    .padding(12.dp),
                                keyboardOptions = KeyboardOptions.Default.copy(
                                    keyboardType = KeyboardType.Number
                                )
                            )
                            Box() {
                                Button(
                                    onClick = {expandedUpper = !expandedUpper},
                                    modifier = Modifier
                                        .padding(12.dp)
                                ) {
                                    Text(text = selectedCurrencyUpper?.code ?: "---")
                                }
                                DropdownMenu(
                                    expanded = expandedUpper,
                                    onDismissRequest = {expandedUpper = false},
                                    modifier = Modifier
                                        .heightIn(max = 250.dp)
                                        .wrapContentWidth()
                                ) {
                                    safeRates.forEach { item ->
                                        DropdownMenuItem(
                                            onClick = {
                                                selectedCurrencyUpper = item
                                                expandedUpper = false
                                            },
                                            text = {Text(item.code)}
                                        )
                                    }
                                }
                            }
                        }

                        RotatingButton(exchangeDirectionDown)

                        Row (
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            OutlinedTextField(
                                value = exchangeValueLower,
                                onValueChange = { exchangeValueLower = it},
                                modifier = Modifier
                                    .width(200.dp)
                                    .padding(12.dp),
                                keyboardOptions = KeyboardOptions.Default.copy(
                                    keyboardType = KeyboardType.Number
                                )
                            )
                            Box() {
                                Button(
                                    onClick = {expandedLower = !expandedLower},
                                    modifier = Modifier
                                        .padding(12.dp)
                                ) {
                                    Text(text = selectedCurrencyLower?.code ?: "---")
                                }
                                DropdownMenu(
                                    expanded = expandedLower,
                                    onDismissRequest = {expandedLower = false},
                                    modifier = Modifier
                                        .heightIn(max = 250.dp)
                                        .wrapContentWidth()
                                ) {
                                    safeRates.forEach { item ->
                                        DropdownMenuItem(
                                            onClick = {
                                                selectedCurrencyLower = item
                                                expandedLower = false
                                            },
                                            text = {Text(item.code)}
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}