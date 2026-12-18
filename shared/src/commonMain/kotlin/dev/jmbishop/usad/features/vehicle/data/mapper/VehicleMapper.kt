package dev.jmbishop.usad.features.vehicle.data.mapper

import dev.jmbishop.usad.core.common.util.unitToMeter
import dev.jmbishop.usad.features.vehicle.create.ui.state.AddVehicleUIState
import dev.jmbishop.usad.features.vehicle.data.local.entity.VehicleEntity
import dev.jmbishop.usad.features.vehicle.domain.model.VehicleModel
import dev.jmbishop.usad.features.vehicle.domain.model.VehicleTypeModel
import kotlin.time.Clock
import kotlin.time.Instant

fun AddVehicleUIState.toVehicleModel(
    installationId: String,
    currentTime: Instant = Clock.System.now()
): VehicleModel {
    return VehicleModel(
        installationId = installationId,
        vehicleName = vehicleName.trim(),
        vehicleType = requireNotNull(vehicleType) {
            "Vehicle type must be selected."
        },
        brand = vehicleBrand.trim().ifBlank { null },
        vehicleModel = vehicleModel.trim().ifBlank { null },
        odometerInMeter = odometerReading.trim().toLong()
            .unitToMeter(preferredDistanceUnit),
        createdAt = currentTime,
        updatedAt = currentTime
    )
}

fun VehicleModel.toEntity(): VehicleEntity {
    return VehicleEntity(
        id = id,
        installationId = installationId,
        vehicleName = vehicleName,
        vehicleTypeId = vehicleType.id,
        vehicleType = vehicleType.type,
        vehicleBrand = brand,
        vehicleModel = vehicleModel,
        odometerInMeter = odometerInMeter,
        isActive = isActive,
        createdAt = createdAt,
        updatedAt = updatedAt
    )
}

fun VehicleEntity.toModel(): VehicleModel {
    return VehicleModel(
        id = id,
        installationId = installationId,
        vehicleName = vehicleName,
        vehicleType = VehicleTypeModel(
            id = vehicleTypeId,
            type = vehicleType,
            name = vehicleType.name,
            isActive = true
        ),
        brand = vehicleBrand,
        vehicleModel = vehicleModel,
        odometerInMeter = odometerInMeter,
        isActive = isActive,
        createdAt = createdAt,
        updatedAt = updatedAt
    )
}

