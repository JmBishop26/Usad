package dev.jmbishop.usad.core.ui.components

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier


@Composable
expect fun UsadGifImage(
    resource: String,
    modifier: Modifier = Modifier,
    contentDescription: String? = null,
)