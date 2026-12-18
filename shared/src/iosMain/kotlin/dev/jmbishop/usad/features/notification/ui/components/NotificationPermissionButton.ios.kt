package dev.jmbishop.usad.features.notification.ui.components

import androidx.compose.runtime.Composable
import dev.jmbishop.usad.core.ui.components.UsadButton
import kotlinx.cinterop.ExperimentalForeignApi
import platform.UserNotifications.UNAuthorizationOptionAlert
import platform.UserNotifications.UNAuthorizationOptionBadge
import platform.UserNotifications.UNAuthorizationOptionSound
import platform.UserNotifications.UNUserNotificationCenter

@OptIn(ExperimentalForeignApi::class)
@Composable
actual fun NotificationPermissionButton(
    onPermissionGranted: () -> Unit
) {
    UsadButton(
        onClick = {
            UNUserNotificationCenter
                .currentNotificationCenter()
                .requestAuthorizationWithOptions(
                    UNAuthorizationOptionAlert or
                            UNAuthorizationOptionBadge or
                            UNAuthorizationOptionSound
                ) { granted, error ->
                    if (granted) {
                        onPermissionGranted()
                    }
                }
        },
        text = "Enable Notifications"
    )
}