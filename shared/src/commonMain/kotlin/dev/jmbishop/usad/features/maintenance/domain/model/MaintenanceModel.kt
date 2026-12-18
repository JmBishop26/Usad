package dev.jmbishop.usad.features.maintenance.domain.model

import kotlin.time.Instant

data class MaintenanceModel(
    val id: Long = 0,
    val vehicleId: Long = -1, //replace with vehicle id when saving inside the transaction
    val name: String,
    val description: String? = null,
    val startingOdometerInMeters: Long,
    val intervalInMeters: Long,
    val isNotificationEnabled: Boolean = true,
    val isActive: Boolean = true,
    val createdAt: Instant,
    val updatedAt: Instant
)
