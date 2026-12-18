package dev.jmbishop.usad.features.maintenance.domain.usecase

import dev.jmbishop.usad.features.maintenance.domain.model.MaintenanceRecordModel
import dev.jmbishop.usad.features.maintenance.domain.repository.MaintenanceRecordRepository
import kotlin.time.Clock

class ExecuteMaintenanceUseCase(
    private val maintenanceRecordRepository: MaintenanceRecordRepository
) {

    suspend operator fun invoke(
        maintenanceId: Long,
        odometerInMeters: Long,
        cost: Long? = null,
        notes: String? = null
    ): Long {

        val sysDate = Clock.System.now()

        val maintenanceRecord = MaintenanceRecordModel(
            maintenanceId = maintenanceId,
            performedAt = sysDate,
            odometerInMeters = odometerInMeters,
            cost = cost,
            notes = notes,
            createdAt = sysDate
        )

        return maintenanceRecordRepository.addMaintenanceRecord(
            maintenanceRecord
        )
    }
}