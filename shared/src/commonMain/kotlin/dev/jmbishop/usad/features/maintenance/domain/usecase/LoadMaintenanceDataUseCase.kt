package dev.jmbishop.usad.features.maintenance.domain.usecase

import dev.jmbishop.usad.core.domain.usecase.ObserveUserVehiclesUseCase
import dev.jmbishop.usad.features.dashboard.data.mapper.toMaintenanceItemModel
import dev.jmbishop.usad.features.maintenance.domain.model.MaintenanceDataModel
import dev.jmbishop.usad.features.maintenance.domain.model.MaintenanceItemModel
import dev.jmbishop.usad.features.maintenance.domain.repository.MaintenanceRepository
import dev.jmbishop.usad.features.maintenance.ui.enums.MaintenanceStatus
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.map

class LoadMaintenanceDataUseCase(
    private val maintenanceRepository: MaintenanceRepository,
    private val observeUserVehiclesUseCase: ObserveUserVehiclesUseCase
) {
    @OptIn(ExperimentalCoroutinesApi::class)
    operator fun invoke(): Flow<MaintenanceDataModel> {

        return observeUserVehiclesUseCase()
            .flatMapLatest { userVehicles ->
                val activeVehicle = userVehicles.activeVehicle
                val preferredDistanceUnit = userVehicles.userData.preferredDistanceUnit


                maintenanceRepository.observeMaintenanceWithRecordsList(activeVehicle.id)
                    .map { maintenanceWithRecordModels ->
                        MaintenanceDataModel(
                            maintenanceList = maintenanceWithRecordModels.map {
                                it.toMaintenanceItemModel(
                                    preferredDistanceUnit = preferredDistanceUnit,
                                    currentOdometerInMeters = activeVehicle.odometerInMeter
                                )
                            }.sortedWith(maintenancePriorityComparator),
                            preferredDistanceUnit = preferredDistanceUnit
                        )
                    }
            }
    }
}

val maintenancePriorityComparator = compareBy<MaintenanceItemModel> {
    when (it.status) {
        MaintenanceStatus.DUE -> 0
        MaintenanceStatus.UPCOMING -> 1
        MaintenanceStatus.OVERDUE -> 2
    }
}.thenBy {
    when (it.status) {
        MaintenanceStatus.DUE,
        MaintenanceStatus.UPCOMING -> it.remainingDistance

        MaintenanceStatus.OVERDUE -> -it.overdueDistance
    }
}