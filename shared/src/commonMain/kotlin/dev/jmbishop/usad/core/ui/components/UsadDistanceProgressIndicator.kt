package dev.jmbishop.usad.core.ui.components

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import dev.jmbishop.usad.core.ui.LocalUsadColors

@Composable
fun DistanceProgressIndicator(
    progress: Float,
    height: Dp = 8.dp,
) {
    val progressColor by animateColorAsState(
        targetValue = getProgressColor(progress),
        animationSpec = tween(durationMillis = 500),
        label = "ProgressColor"
    )

    LinearProgressIndicator(
        progress = { progress.coerceIn(0f, 1f) },
        modifier = Modifier.fillMaxWidth().height(height),
        color = progressColor,
        trackColor = MaterialTheme.colorScheme.outline,
        gapSize = 0.dp,
        strokeCap = StrokeCap.Square,
        drawStopIndicator = {}
    )
}

@Composable
private fun getProgressColor(progress: Float): Color {
    val value = progress.coerceAtLeast(0f)
    val colors = LocalUsadColors.current

    return when {
        value < 0.70f -> colors.success
        value < 0.85f -> colors.warning
        value < 1f -> colors.orange
        else -> colors.error
    }
}