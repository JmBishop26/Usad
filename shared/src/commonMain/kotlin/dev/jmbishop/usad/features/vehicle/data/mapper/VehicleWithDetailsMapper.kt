package dev.jmbishop.usad.features.vehicle.data.mapper

import dev.jmbishop.usad.features.maintenance.data.mapper.toModel
import dev.jmbishop.usad.features.trip.data.mapper.toModel
import dev.jmbishop.usad.features.vehicle.data.local.relation.VehicleWithDetailsEntity
import dev.jmbishop.usad.features.vehicle.domain.model.VehicleWithDetailsModel

fun VehicleWithDetailsEntity.toModel(): VehicleWithDetailsModel {
    return VehicleWithDetailsModel(
        vehicle = vehicle.toModel(),
        maintenanceList = maintenanceList.map { it.toModel() },
        tripList = trips.map { it.toModel() }
    )
}