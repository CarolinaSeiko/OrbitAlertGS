package com.CarolinaSophiaKevin.orbitalert.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.CarolinaSophiaKevin.orbitalert.ui.components.LogoAnimated
import kotlinx.coroutines.delay

@Composable
fun SplashScreen(
    onNavigateToIntro: () -> Unit
) {
    LaunchedEffect(Unit) {
        delay(3000)
        onNavigateToIntro()}

    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        LogoAnimated()

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = "OrbitAlert",
            fontSize = 32.sp,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.primary
        )

        Text(
            text = "Monitoramento climático",
            fontSize = 16.sp,
            color = MaterialTheme.colorScheme.onBackground
        )
    }
}
