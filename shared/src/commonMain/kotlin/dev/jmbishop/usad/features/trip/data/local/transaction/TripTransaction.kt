package dev.jmbishop.usad.features.trip.data.local.transaction

import androidx.room.immediateTransaction
import androidx.room.useWriterConnection
import dev.jmbishop.usad.core.data.db.UsadDatabase
import dev.jmbishop.usad.features.trip.data.local.dao.TripDao
import dev.jmbishop.usad.features.trip.data.local.entity.TripEntity
import dev.jmbishop.usad.features.vehicle.data.local.transaction.VehicleTransaction
import dev.jmbishop.usad.features.vehicle.domain.enums.OdometerUpdateReason

class TripTransaction(
    private val vehicleTransaction: VehicleTransaction,
    private val tripDao: TripDao,
    private val database: UsadDatabase,
) {

    suspend fun insertTripAndIncrementVehicleOdometer(
        tripEntity: TripEntity, odometerUpdateReason: OdometerUpdateReason, installationId: String
    ): Long {
        return database.useWriterConnection { transactor ->
            transactor.immediateTransaction {
                val vehicleId = tripEntity.vehicleId
                val odometerForIncrement = tripEntity.distanceInMeters

                val tripId = tripDao.insertTrip(tripEntity)

                vehicleTransaction.updateVehicleOdometerAndInsertOdometerHistory(
                    vehicleId,
                    odometerForIncrement,
                    odometerUpdateReason,
                    installationId
                )

                tripId
            }
        }
    }

}