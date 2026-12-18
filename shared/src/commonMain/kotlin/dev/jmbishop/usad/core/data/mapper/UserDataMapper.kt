package dev.jmbishop.usad.core.data.mapper

import dev.jmbishop.usad.core.data.entity.UserDataEntity
import dev.jmbishop.usad.core.domain.model.UserData


fun UserDataEntity.toDomain(): UserData {
    return UserData(
        id = this.id,
        installationId = this.installationId,
        activeVehicleId = this.activeVehicleId,
        preferredDistanceUnit = this.preferredDistanceUnit
    )
}

fun UserData.toEntity(): UserDataEntity {
    return UserDataEntity(id = this.id, installationId = this.installationId)
}