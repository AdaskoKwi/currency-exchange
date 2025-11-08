package com.example.currencyexhange

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.currencyexhange.ui.theme.CurrencyExhangeTheme
import com.example.currencyexhange.view.MainAppView

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            CurrencyExhangeTheme {
                MainAppView()
            }
        }
    }
}