package dev.jmbishop.usad.core.ui.enums

import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

enum class BackgroundType {
    SOLID,
    OVERLAY
}

@Composable
fun BackgroundType.getBackgroundColor(): Color {
    return when (this) {
        BackgroundType.SOLID -> MaterialTheme.colorScheme.background

        BackgroundType.OVERLAY -> MaterialTheme.colorScheme.scrim.copy(alpha = 0.35f)
    }
}