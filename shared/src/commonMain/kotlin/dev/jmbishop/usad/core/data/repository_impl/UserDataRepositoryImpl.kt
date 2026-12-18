package dev.jmbishop.usad.core.data.repository_impl

import dev.jmbishop.usad.core.data.dao.UserDataDao
import dev.jmbishop.usad.core.data.entity.UserDataEntity
import dev.jmbishop.usad.core.data.mapper.toDomain
import dev.jmbishop.usad.core.domain.model.UserData
import dev.jmbishop.usad.core.domain.repository.UserDataRepository
import dev.jmbishop.usad.features.vehicle.domain.enums.DistanceUnit
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import kotlin.uuid.Uuid

class UserDataRepositoryImpl(
    val userDataDao: UserDataDao
) : UserDataRepository {
    override suspend fun getUserData(): UserData? {
        return userDataDao.getUserData()?.toDomain()
    }

    override suspend fun getOrCreateUserData(): UserData {
        val existing = userDataDao.getUserData()

        if (existing != null) {
            return existing.toDomain()
        }

        val newUserData = UserDataEntity(
            installationId = Uuid.random().toString()
        )

        userDataDao.insert(newUserData)

        return userDataDao.getUserData()!!.toDomain()
    }

    override suspend fun updateActiveVehicleId(vehicleId: Long) {
        userDataDao.updateVehicleId(vehicleId)
    }

    override suspend fun updateActiveVehicleAndPreferredDistanceUnit(
        vehicleId: Long?,
        preferredUnit: DistanceUnit
    ) {
        userDataDao.updateActiveVehicleAndPreferredDistanceUnit(vehicleId, preferredUnit)
    }

    override suspend fun updatePreferredDistanceUnit(unit: DistanceUnit) {
        userDataDao.updatePreferredDistanceUnit(unit)
    }

    override fun observeUserData(): Flow<UserData?> {
        return userDataDao.observeUserData().map { entity ->
            entity?.toDomain()
        }
    }
}