package dev.jmbishop.usad.core.domain.repository

import dev.jmbishop.usad.core.domain.model.UserData
import dev.jmbishop.usad.features.vehicle.domain.enums.DistanceUnit
import kotlinx.coroutines.flow.Flow

interface UserDataRepository {
    suspend fun getUserData(): UserData?
    suspend fun getOrCreateUserData(): UserData

    suspend fun updateActiveVehicleId(vehicleId: Long)

    suspend fun updateActiveVehicleAndPreferredDistanceUnit(
        vehicleId: Long?,
        preferredUnit: DistanceUnit
    )

    suspend fun updatePreferredDistanceUnit(unit: DistanceUnit)

    fun observeUserData(): Flow<UserData?>
}