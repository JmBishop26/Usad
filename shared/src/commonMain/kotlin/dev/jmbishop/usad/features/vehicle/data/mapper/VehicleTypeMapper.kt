package dev.jmbishop.usad.features.vehicle.data.mapper

import dev.jmbishop.usad.features.vehicle.data.local.entity.VehicleTypeEntity
import dev.jmbishop.usad.features.vehicle.domain.model.VehicleTypeModel


fun VehicleTypeEntity.toDomain(): VehicleTypeModel {
    return VehicleTypeModel(
        id = this.id,
        type = this.type,
        name = this.name,
        isActive = this.isActive,
    )
}