package dev.jmbishop.usad.core.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.zIndex
import dev.jmbishop.usad.features.notification.domain.model.AppNotificationModel

@Composable
fun UsadNotificationHost(
    modifier: Modifier,
    notifications: List<AppNotificationModel>,
    onDismiss: (Int) -> Unit,
    onNotificationClick: (Long, Long, Int) -> Unit,
) {
    val visibleNotifications = notifications.take(2)
    val remainingCount = notifications.size - visibleNotifications.size

    Column(
        modifier = modifier
            .fillMaxWidth()
            .zIndex(1f)
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        visibleNotifications.forEachIndexed { index, notification ->
            UsadNotificationItem(
                notification = notification,
                shouldAutoDismiss = index == 0,
                onDismiss = {
                    onDismiss(notification.id)
                },
                onClick = {
                    onNotificationClick(
                        notification.maintenanceId,
                        notification.vehicleId,
                        notification.id
                    )
                }
            )
        }

        if (remainingCount > 0) {
            Text(
                text = "+$remainingCount more notifications",
                modifier = Modifier.align(Alignment.End),
                style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}