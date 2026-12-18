package dev.jmbishop.usad.features.maintenance.domain.model

import dev.jmbishop.usad.features.maintenance.ui.enums.MaintenanceStatus

data class MaintenanceItemModel(
    val id: Long,
    val name: String,
    val usedDistance: Long,
    val interval: Long,
    val remainingDistance: Long,
    val overdueDistance: Long,
    val status: MaintenanceStatus,
    val progressPercentage: Float,
)