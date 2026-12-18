package dev.jmbishop.usad.features.maintenance.domain.usecase

import dev.jmbishop.usad.core.domain.usecase.ObserveUserVehiclesUseCase
import dev.jmbishop.usad.features.maintenance.data.local.dao.MaintenanceDao
import dev.jmbishop.usad.features.maintenance.data.mapper.toEntity
import dev.jmbishop.usad.features.maintenance.data.mapper.toModel
import dev.jmbishop.usad.features.maintenance.ui.state.MaintenanceItemUIState
import dev.jmbishop.usad.features.vehicle.data.local.dao.VehicleDao
import dev.jmbishop.usad.features.vehicle.domain.exceptions.InvalidVehicleException
import dev.jmbishop.usad.features.vehicle.domain.exceptions.VehicleNotFoundException
import kotlinx.coroutines.flow.first

class AddMaintenanceItemUseCase(
    private val maintenanceDao: MaintenanceDao,
    private val vehicleDao: VehicleDao,
    private val userDataUseCase: ObserveUserVehiclesUseCase
) {

    suspend operator fun invoke(
        vehicleId: Long,
        maintenanceItemUiStateList: List<MaintenanceItemUIState>
    ) {
        val userVehicleData = userDataUseCase().first()

        if (userVehicleData.activeVehicle.id != vehicleId) {
            throw InvalidVehicleException("There is an error adding maintenance to this vehicle: $vehicleId")
        }

        val installationId = userVehicleData.userData.installationId
        val vehicle = vehicleDao.getVehicleById(installationId, vehicleId)
            ?: throw VehicleNotFoundException("Vehicle $vehicleId does not exist.")
        val preferredDistanceUnit = userVehicleData.userData.preferredDistanceUnit
        val odometerInMeter = vehicle.odometerInMeter

        val maintenanceModelList = maintenanceItemUiStateList.map {
            it.toModel(
                intervalUnit = preferredDistanceUnit,
                startingOdometer = odometerInMeter
            ).toEntity(
                vehicleId = vehicleId,
                startingOdometer = odometerInMeter
            )
        }

        maintenanceDao.insertMaintenanceList(maintenanceModelList)
    }
}