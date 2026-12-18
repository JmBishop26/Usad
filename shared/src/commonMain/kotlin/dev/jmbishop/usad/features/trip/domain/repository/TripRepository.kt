package dev.jmbishop.usad.features.trip.domain.repository

import dev.jmbishop.usad.features.trip.domain.model.TripModel
import dev.jmbishop.usad.features.vehicle.domain.enums.OdometerUpdateReason
import kotlinx.coroutines.flow.Flow

interface TripRepository {

    suspend fun insertTripRecord(
        tripModel: TripModel,
        odometerUpdateReason: OdometerUpdateReason,
        installationId: String
    )

    fun observeTripList(vehicleId: Long): Flow<List<TripModel>>
}