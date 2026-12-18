package dev.jmbishop.usad.features.notification.ui.components

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect

@Composable
actual fun NotificationPermissionRequester(
    requestToken: Int,
    onPermissionResult: (Boolean) -> Unit
) {
    LaunchedEffect(requestToken) {
        if (requestToken > 0) {
            onPermissionResult(true)
        }
    }
}
