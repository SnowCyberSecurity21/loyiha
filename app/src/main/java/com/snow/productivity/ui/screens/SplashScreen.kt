package com.snow.productivity.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.airbnb.lottie.compose.*
import com.snow.productivity.R
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.withTimeoutOrNull

@Composable
fun SplashScreen(onFinished: () -> Unit) {
    val latestOnFinished = rememberUpdatedState(onFinished)

    val composition by rememberLottieComposition(
        LottieCompositionSpec.RawRes(R.raw.check_animation)
    )

    val lottieProgress = animateLottieCompositionAsState(
        composition = composition,
        iterations = 1,
        isPlaying = true,
        restartOnPlay = false
    )
    val progress by lottieProgress

    LaunchedEffect(Unit) {
        withTimeoutOrNull(3_000) {
            snapshotFlow { lottieProgress.value }
                .first { it >= 0.99f }
        }
        delay(250)
        latestOnFinished.value()
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF010409)),
        contentAlignment = Alignment.Center
    ) {
        LottieAnimation(
            composition = composition,
            progress = { progress },
            modifier = Modifier.size(200.dp)
        )
    }
}
