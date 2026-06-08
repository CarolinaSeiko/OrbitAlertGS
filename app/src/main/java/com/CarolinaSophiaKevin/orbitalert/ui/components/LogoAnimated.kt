package com.CarolinaSophiaKevin.orbitalert.ui.components

import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.CarolinaSophiaKevin.orbitalert.R
import com.airbnb.lottie.compose.LottieAnimation
import com.airbnb.lottie.compose.LottieCompositionSpec
import com.airbnb.lottie.compose.LottieConstants
import com.airbnb.lottie.compose.animateLottieCompositionAsState
import com.airbnb.lottie.compose.rememberLottieComposition

@Composable
fun LogoAnimated() {
    val composition = rememberLottieComposition(
        LottieCompositionSpec.RawRes(R.raw.splash_orbitalert)
    )

    val progress = animateLottieCompositionAsState(
        composition = composition.value,
        iterations = LottieConstants.IterateForever
    )

    LottieAnimation(
        composition = composition.value,
        progress = {
            progress.value
        },
        modifier = Modifier.size(220.dp)
    )
}