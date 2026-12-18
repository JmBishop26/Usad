package dev.jmbishop.usad.features.maintenance.domain.model

import kotlin.time.Instant

data class MaintenanceRecordModel(
    val id: Long = 0,
    val maintenanceId: Long,
    val performedAt: Instant,
    val odometerInMeters: Long,
    val cost: Long? = null,
    val notes: String? = null,
    val createdAt: Instant
)