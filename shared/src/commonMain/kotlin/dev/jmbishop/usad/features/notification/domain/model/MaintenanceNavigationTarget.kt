package dev.jmbishop.usad.features.notification.domain.model

data class MaintenanceNavigationTarget(
    val vehicleId: Long,
    val maintenanceId: Long = 0,
)
