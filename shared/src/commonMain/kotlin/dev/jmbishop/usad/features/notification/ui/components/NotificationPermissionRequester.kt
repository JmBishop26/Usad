package dev.jmbishop.usad.features.notification.ui.components

import androidx.compose.runtime.Composable

@Composable
expect fun NotificationPermissionRequester(
    requestToken: Int,
    onPermissionResult: (Boolean) -> Unit
)
