package com.example.currencyexhange.view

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
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.currencyexhange.components.RotatingButton

@Composable
fun MainAppView() {
    var text by remember { mutableStateOf("") }
    val currencies = listOf("PLN", "EUR", "GBP", "USD", "CHF","PLN", "EUR", "GBP", "USD", "CHF")

    var selectedCurrencyUpper by remember { mutableStateOf(currencies[0]) }
    var selectedCurrencyLower by remember { mutableStateOf(currencies[1]) }

    var expandedUpper by remember { mutableStateOf(false) }
    var expandedLower by remember { mutableStateOf(false) }

    var exchangeDirectionDown = remember { mutableStateOf(true) }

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
        Card (
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White)
        ) {
            Box (
                modifier = Modifier.padding(12.dp),
                contentAlignment = Alignment.Center
            ) {
                Column (
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Row (
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        OutlinedTextField(
                            value = text,
                            onValueChange = { text = it},
                            modifier = Modifier
                                .width(200.dp)
                                .padding(12.dp)
                        )
                        Box() {
                            Button(
                                onClick = {expandedUpper = !expandedUpper},
                                modifier = Modifier
                                    .padding(12.dp)
                            ) {
                                Text(text = selectedCurrencyUpper)
                            }
                            DropdownMenu(
                                expanded = expandedUpper,
                                onDismissRequest = {expandedUpper = false},
                                modifier = Modifier
                                    .heightIn(max = 250.dp)
                                    .wrapContentWidth()
                            ) {
                                currencies.forEach { item ->
                                    DropdownMenuItem(
                                        onClick = {
                                            selectedCurrencyUpper = item
                                            expandedUpper = false
                                        },
                                        text = {Text(item)}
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
                            value = text,
                            onValueChange = { text = it},
                            modifier = Modifier
                                .width(200.dp)
                                .padding(12.dp)
                        )
                        Box() {
                            Button(
                                onClick = {expandedLower = !expandedLower},
                                modifier = Modifier
                                    .padding(12.dp)
                            ) {
                                Text(text = selectedCurrencyLower)
                            }
                            DropdownMenu(
                                expanded = expandedLower,
                                onDismissRequest = {expandedLower = false},
                                modifier = Modifier
                                    .heightIn(max = 250.dp)
                                    .wrapContentWidth()
                            ) {
                                currencies.forEach { item ->
                                    DropdownMenuItem(
                                        onClick = {
                                            selectedCurrencyLower = item
                                            expandedLower = false
                                        },
                                        text = {Text(item)}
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