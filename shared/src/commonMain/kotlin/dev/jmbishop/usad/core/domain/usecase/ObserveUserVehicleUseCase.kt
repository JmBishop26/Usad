package dev.jmbishop.usad.core.domain.usecase

import dev.jmbishop.usad.core.domain.exception.UserDataNotFoundException
import dev.jmbishop.usad.core.domain.model.UserVehiclesModel
import dev.jmbishop.usad.core.domain.repository.UserDataRepository
import dev.jmbishop.usad.features.vehicle.domain.exceptions.NoVehicleFoundException
import dev.jmbishop.usad.features.vehicle.domain.repository.VehicleRepository
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.map

class ObserveUserVehiclesUseCase(
    private val userDataRepository: UserDataRepository,
    private val vehicleRepository: VehicleRepository
) {
    @OptIn(ExperimentalCoroutinesApi::class)
    operator fun invoke(): Flow<UserVehiclesModel> {
        return userDataRepository.observeUserData()
            .flatMapLatest { userData ->
                val currentUserData = userData
                    ?: throw UserDataNotFoundException()

                vehicleRepository.observeVehicles(
                    installationId = currentUserData.installationId
                ).map { vehicleList ->
                    if (vehicleList.isEmpty()) {
                        throw NoVehicleFoundException()
                    }

                    val activeVehicle = vehicleList.firstOrNull {
                        it.id == currentUserData.activeVehicleId
                    } ?: vehicleList.first()

                    UserVehiclesModel(
                        userData = currentUserData,
                        vehicleList = vehicleList,
                        activeVehicle = activeVehicle
                    )
                }
            }
    }
}