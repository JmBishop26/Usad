package dev.jmbishop.usad.core.ui.components

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Modifier
import dev.jmbishop.usad.features.notification.domain.model.AppNotificationModel
import kotlinx.coroutines.delay
import kotlin.time.Duration.Companion.milliseconds

@Composable
fun UsadNotificationItem(
    notification: AppNotificationModel,
    shouldAutoDismiss: Boolean,
    onDismiss: () -> Unit,
    onClick: () -> Unit
) {
    LaunchedEffect(notification.id, shouldAutoDismiss) {
        if (shouldAutoDismiss) {
            delay(3_000L.milliseconds)
            onDismiss()
        }
    }

    UsadNotificationBanner(
        modifier = Modifier.fillMaxWidth(),
        notification = notification,
        onDismiss = onDismiss,
        onClick = onClick
    )
}