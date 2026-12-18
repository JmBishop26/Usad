package dev.jmbishop.usad.features.maintenance.ui.enums

import dev.jmbishop.usad.features.notification.domain.model.AppNotificationModel
import dev.jmbishop.usad.features.notification.ui.enums.NotificationType

enum class MaintenanceStatus {
    UPCOMING,
    DUE,
    OVERDUE;

    fun toNotificationModel(
        maintenanceId: Long,
        maintenanceName: String
    ): AppNotificationModel {
        return when (this) {
            UPCOMING -> AppNotificationModel(
                title = "Maintenance Approaching",
                message = "$maintenanceName is approaching its maintenance interval. Plan your next service soon.",
                type = NotificationType.INFO,
                maintenanceId = maintenanceId,
            )

            DUE -> AppNotificationModel(
                title = "Maintenance Due",
                message = "$maintenanceName has reached its maintenance interval. Schedule your maintenance now.",
                type = NotificationType.WARNING
            )

            OVERDUE -> AppNotificationModel(
                title = "Maintenance Overdue",
                message = "$maintenanceName is overdue for maintenance. Have it serviced as soon as possible.",
                type = NotificationType.ERROR
            )
        }
    }

    companion object {
        fun getStatusFromDistance(
            usedDistanceInMeters: Long,
            intervalInMeters: Long
        ): MaintenanceStatus {
            return when {
                usedDistanceInMeters > intervalInMeters -> OVERDUE
                usedDistanceInMeters == intervalInMeters -> DUE
                else -> UPCOMING
            }
        }
    }
}