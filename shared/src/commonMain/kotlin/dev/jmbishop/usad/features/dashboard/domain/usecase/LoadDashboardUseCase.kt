package dev.jmbishop.usad.features.dashboard.domain.usecase

import dev.jmbishop.usad.core.domain.model.DropdownModel
import dev.jmbishop.usad.core.domain.usecase.ObserveUserVehiclesUseCase
import dev.jmbishop.usad.features.dashboard.data.mapper.toDashboardDataModel
import dev.jmbishop.usad.features.dashboard.domain.model.LoadDashboardResultModel
import dev.jmbishop.usad.features.vehicle.domain.exceptions.VehicleNotFoundException
import dev.jmbishop.usad.features.vehicle.domain.repository.VehicleRepository
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.map


class LoadDashboardUseCase(
    private val observeUserVehiclesUseCase: ObserveUserVehiclesUseCase,
    private val vehicleRepository: VehicleRepository
) {
    @OptIn(ExperimentalCoroutinesApi::class)
    operator fun invoke(): Flow<LoadDashboardResultModel> {
        return observeUserVehiclesUseCase()
            .flatMapLatest { userVehicles ->
                val userData = userVehicles.userData
                val activeVehicle = userVehicles.activeVehicle

                val vehicleDropdownModelList = userVehicles.vehicleList.map {
                    DropdownModel(
                        name = it.vehicleName,
                        value = it.id.toString()
                    )
                }

                vehicleRepository.observeDetailedVehicleById(
                    installationId = userData.installationId,
                    vehicleId = activeVehicle.id
                ).map { selectedVehicle ->
                    val vehicleWithDetails = selectedVehicle
                        ?: throw VehicleNotFoundException(
                            "Active vehicle does not exist"
                        )

                    LoadDashboardResultModel(
                        vehicleDropdownModelList = vehicleDropdownModelList,
                        selectedVehicleName = activeVehicle.vehicleName,
                        selectedVehicleId = activeVehicle.id,
                        dashboardDataModel = vehicleWithDetails.toDashboardDataModel(
                            userData.preferredDistanceUnit
                        ),
                        selectedVehicleType = activeVehicle.vehicleType.type
                    )
                }
            }
    }
}
