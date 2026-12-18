package dev.jmbishop.usad.features.maintenance.domain.usecase

import dev.jmbishop.usad.features.maintenance.domain.repository.MaintenanceRepository

class DeactivateMaintenanceUseCase(
    private val maintenanceRepository: MaintenanceRepository
) {
    suspend operator fun invoke(
        maintenanceId: Long,
        vehicleId: Long
    ): Int {
        return maintenanceRepository.deactivateMaintenance(
            maintenanceId = maintenanceId,
            vehicleId = vehicleId
        )
    }
}
