package dev.jmbishop.usad.features.maintenance.domain.usecase

import dev.jmbishop.usad.core.common.util.meterToUnit
import dev.jmbishop.usad.core.domain.usecase.ObserveUserVehiclesUseCase
import dev.jmbishop.usad.features.dashboard.data.mapper.toMaintenanceItemModel
import dev.jmbishop.usad.features.maintenance.domain.exception.NoMaintenanceFoundException
import dev.jmbishop.usad.features.maintenance.domain.model.MaintenanceDetailsModel
import dev.jmbishop.usad.features.maintenance.domain.repository.MaintenanceRepository
import dev.jmbishop.usad.features.vehicle.domain.exceptions.NoVehicleFoundException
import dev.jmbishop.usad.features.vehicle.domain.repository.VehicleRepository
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.map

class LoadMaintenanceDetailsUseCase(
    private val maintenanceRepository: MaintenanceRepository,
    private val observeUserVehiclesUseCase: ObserveUserVehiclesUseCase,
    private val vehicleRepository: VehicleRepository
) {

    @OptIn(ExperimentalCoroutinesApi::class)
    operator fun invoke(
        maintenanceId: Long,
        vehicleId: Long
    ): Flow<MaintenanceDetailsModel> {

        val maintenanceFlow = maintenanceRepository.observeMaintenanceWithRecords(
            maintenanceId = maintenanceId,
            vehicleId = vehicleId
        ).map { maintenance ->
            maintenance?.copy(
                records = maintenance.records.sortedByDescending { it.performedAt }
            ) ?: throw NoMaintenanceFoundException(
                "Maintenance Item $maintenanceId for vehicle: $vehicleId not found."
            )
        }

        return observeUserVehiclesUseCase().flatMapLatest { userVehicles ->

            val preferredDistanceUnit = userVehicles.userData.preferredDistanceUnit

            vehicleRepository.observeVehicleById(
                installationId = userVehicles.userData.installationId,
                vehicleId = vehicleId
            ).combine(maintenanceFlow) { vehicle, maintenanceWithRecords ->

                val currentVehicle = vehicle ?: throw NoVehicleFoundException()
                val currentOdometer = currentVehicle.odometerInMeter

                MaintenanceDetailsModel(
                    maintenanceWithRecordsModel = maintenanceWithRecords,
                    maintenanceItemModel = maintenanceWithRecords.toMaintenanceItemModel(
                        preferredDistanceUnit = preferredDistanceUnit,
                        currentOdometerInMeters = currentVehicle.odometerInMeter
                    ),
                    preferredDistanceUnit = preferredDistanceUnit,
                    currentOdometer = currentOdometer.meterToUnit(preferredDistanceUnit)
                )
            }
        }
    }
}