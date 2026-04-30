package com.snow.productivity.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.airbnb.lottie.compose.*
import com.snow.productivity.R
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.withTimeoutOrNull

/**
 * Modal dialog that plays the success Lottie animation once, then calls [onDone].
 * Shown after the user saves a note or task.
 */
@Composable
fun SuccessAnimationDialog(onDone: () -> Unit) {
    val latestOnDone = rememberUpdatedState(onDone)
    val composition by rememberLottieComposition(
        LottieCompositionSpec.RawRes(R.raw.success_animation)
    )
    val lottieProgress = animateLottieCompositionAsState(
        composition = composition,
        iterations = 1,
        isPlaying = true,
        restartOnPlay = false
    )
    val progress by lottieProgress

    LaunchedEffect(Unit) {
        withTimeoutOrNull(2_500) {
            snapshotFlow { lottieProgress.value }.first { it >= 0.99f }
        }
        delay(150)
        latestOnDone.value()
    }

    Dialog(
        onDismissRequest = {},
        properties = DialogProperties(
            dismissOnBackPress = false,
            dismissOnClickOutside = false,
            usePlatformDefaultWidth = false
        )
    ) {
        Box(
            modifier = Modifier
                .size(200.dp)
                .background(Color(0xFF0D1117), RoundedCornerShape(24.dp)),
            contentAlignment = Alignment.Center
        ) {
            LottieAnimation(
                composition = composition,
                progress = { progress },
                modifier = Modifier.size(160.dp)
            )
        }
    }
}
