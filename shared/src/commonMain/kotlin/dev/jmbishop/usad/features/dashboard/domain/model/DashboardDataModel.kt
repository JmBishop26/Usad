package dev.jmbishop.usad.features.dashboard.domain.model

import dev.jmbishop.usad.features.maintenance.domain.model.MaintenanceItemModel
import dev.jmbishop.usad.features.vehicle.domain.enums.DistanceUnit
import kotlin.time.Duration
import kotlin.time.Instant

data class DashboardDataModel(
    val preferredDistanceUnit: DistanceUnit,
    val mileageCardData: MileageCardData,
    val maintenanceItemModelList: List<MaintenanceItemModel>,
    val tripCardData: TripCardData,
)

data class MileageCardData(
    val currentOdometer: Long,
    val lastUpdatedAt: Instant,
    val priorityMaintenanceItemModelList: List<MaintenanceItemModel>
)

data class TripCardData(
    val distance: Long,
    val averageSpeed: Double,
    val rideDuration: Duration,
    val tripCount: Int,
)