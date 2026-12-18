package dev.jmbishop.usad.features.vehicle.domain.usecase

import dev.jmbishop.usad.core.domain.repository.UserDataRepository
import dev.jmbishop.usad.features.maintenance.data.mapper.toModel
import dev.jmbishop.usad.features.vehicle.create.ui.state.AddVehicleUIState
import dev.jmbishop.usad.features.vehicle.data.mapper.toVehicleModel
import dev.jmbishop.usad.features.vehicle.domain.exceptions.DuplicateVehicleNameException
import dev.jmbishop.usad.features.vehicle.domain.repository.VehicleRepository

class AddVehicleUseCase(
    private val userDataRepository: UserDataRepository,
    private val vehicleRepository: VehicleRepository
) {

    suspend operator fun invoke(uiState: AddVehicleUIState) {
        val userData = userDataRepository.getUserData()
            ?: userDataRepository.getOrCreateUserData()

        val vehicleModel = uiState.toVehicleModel(userData.installationId)

        val maintenanceModelList = if (uiState.addMaintenanceLater) {
            emptyList()
        } else {
            uiState.maintenanceItemList.map {
                it.toModel(
                    intervalUnit = uiState.preferredDistanceUnit,
                    startingOdometer = vehicleModel.odometerInMeter
                )
            }
        }

        if (vehicleRepository.existsByName(
                userData.installationId,
                vehicleModel.vehicleName
            )
        ) {
            throw DuplicateVehicleNameException()
        }

        vehicleRepository.insertVehicle(
            vehicleModel,
            maintenanceModelList,
            uiState.preferredDistanceUnit
        )
    }
}