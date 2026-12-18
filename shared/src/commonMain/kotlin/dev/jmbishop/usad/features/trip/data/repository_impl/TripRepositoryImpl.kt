package dev.jmbishop.usad.features.trip.data.repository_impl

import dev.jmbishop.usad.features.trip.data.local.dao.TripDao
import dev.jmbishop.usad.features.trip.data.local.transaction.TripTransaction
import dev.jmbishop.usad.features.trip.data.mapper.toEntity
import dev.jmbishop.usad.features.trip.data.mapper.toModel
import dev.jmbishop.usad.features.trip.domain.model.TripModel
import dev.jmbishop.usad.features.trip.domain.repository.TripRepository
import dev.jmbishop.usad.features.vehicle.domain.enums.OdometerUpdateReason
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class TripRepositoryImpl(
    private val tripDao: TripDao,
    private val tripTransaction: TripTransaction
) : TripRepository {

    override suspend fun insertTripRecord(
        tripModel: TripModel,
        odometerUpdateReason: OdometerUpdateReason,
        installationId: String
    ) {
        tripTransaction.insertTripAndIncrementVehicleOdometer(
            tripModel.toEntity(),
            odometerUpdateReason,
            installationId
        )
    }

    override fun observeTripList(vehicleId: Long): Flow<List<TripModel>> {
        return tripDao.observeTripList(vehicleId).map { entities ->
            entities.map { it.toModel() }
        }
    }

}