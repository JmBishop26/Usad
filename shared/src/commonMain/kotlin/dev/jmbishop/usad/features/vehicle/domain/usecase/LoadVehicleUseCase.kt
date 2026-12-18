package dev.jmbishop.usad.features.vehicle.domain.usecase

import dev.jmbishop.usad.core.domain.usecase.ObserveUserVehiclesUseCase
import dev.jmbishop.usad.features.vehicle.domain.model.VehicleDisplayDataModel
import dev.jmbishop.usad.features.vehicle.domain.repository.VehicleRepository
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.map

class LoadVehicleUseCase(
    private val userVehiclesUseCase: ObserveUserVehiclesUseCase,
    private val vehicleRepository: VehicleRepository
) {

    @OptIn(ExperimentalCoroutinesApi::class)
    operator fun invoke(): Flow<VehicleDisplayDataModel> {
        return userVehiclesUseCase.invoke().flatMapLatest {
            val installationId = it.userData.installationId
            val preferredDistanceUnit = it.userData.preferredDistanceUnit

            vehicleRepository.observeVehicles(installationId).map { modelList ->
                VehicleDisplayDataModel(
                    vehicleModelList = modelList,
                    preferredDistanceUnit = preferredDistanceUnit
                )
            }
        }
    }
}