package dev.jmbishop.usad.features.vehicle.domain.usecase

import dev.jmbishop.usad.core.domain.usecase.ObserveUserVehiclesUseCase
import dev.jmbishop.usad.features.vehicle.data.local.transaction.VehicleTransaction
import dev.jmbishop.usad.features.vehicle.domain.enums.OdometerUpdateReason
import kotlinx.coroutines.flow.first

class AdjustVehicleOdometerUseCase(
    private val observeUserVehiclesUseCase: ObserveUserVehiclesUseCase,
    private val vehicleTransaction: VehicleTransaction
) {

    suspend operator fun invoke(
        vehicleId: Long,
        newOdometerInMeters: Long
    ) {
        val userData = observeUserVehiclesUseCase.invoke().first()
        val installationId = userData.userData.installationId

        vehicleTransaction.updateVehicleOdometerAndInsertOdometerHistory(
            vehicleId = vehicleId,
            newOdometerInMeters = newOdometerInMeters,
            odometerUpdateReason = OdometerUpdateReason.MANUAL_UPDATE,
            installationId = installationId
        )
    }
}