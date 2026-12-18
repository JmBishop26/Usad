package dev.jmbishop.usad.features.notification.domain.model

import dev.jmbishop.usad.features.notification.ui.enums.NotificationType

data class AppNotificationModel(
    val id: Int = 0,
    val maintenanceId: Long = 0,
    val title: String,
    val message: String,
    val type: NotificationType,
    val vehicleId: Long = 0
)