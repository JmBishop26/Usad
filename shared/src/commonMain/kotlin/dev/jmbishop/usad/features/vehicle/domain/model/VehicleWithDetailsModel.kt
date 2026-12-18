package dev.jmbishop.usad.features.vehicle.domain.model

import dev.jmbishop.usad.features.maintenance.domain.model.MaintenanceWithRecordsModel
import dev.jmbishop.usad.features.trip.domain.model.TripModel

data class VehicleWithDetailsModel(
    val vehicle: VehicleModel,
    val maintenanceList: List<MaintenanceWithRecordsModel> = emptyList(),
    val tripList: List<TripModel> = emptyList()
)