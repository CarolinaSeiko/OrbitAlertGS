package com.CarolinaSophiaKevin.orbitalert

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.CarolinaSophiaKevin.orbitalert.navigation.AppNavigation
import com.CarolinaSophiaKevin.orbitalert.ui.theme.OrbitAlertTheme


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            OrbitAlertTheme {
                AppNavigation()
            }
        }
    }
}