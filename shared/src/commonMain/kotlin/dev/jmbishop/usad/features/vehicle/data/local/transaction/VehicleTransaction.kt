package dev.jmbishop.usad.features.vehicle.data.local.transaction

import androidx.room.immediateTransaction
import androidx.room.useWriterConnection
import dev.jmbishop.usad.core.data.dao.UserDataDao
import dev.jmbishop.usad.core.data.db.UsadDatabase
import dev.jmbishop.usad.features.maintenance.data.local.dao.MaintenanceDao
import dev.jmbishop.usad.features.maintenance.data.mapper.toEntity
import dev.jmbishop.usad.features.maintenance.domain.model.MaintenanceModel
import dev.jmbishop.usad.features.vehicle.data.local.dao.OdometerHistoryDao
import dev.jmbishop.usad.features.vehicle.data.local.dao.VehicleDao
import dev.jmbishop.usad.features.vehicle.data.local.entity.OdometerHistoryEntity
import dev.jmbishop.usad.features.vehicle.data.local.entity.VehicleEntity
import dev.jmbishop.usad.features.vehicle.domain.enums.DistanceUnit
import dev.jmbishop.usad.features.vehicle.domain.enums.OdometerUpdateReason
import dev.jmbishop.usad.features.vehicle.domain.exceptions.VehicleNotFoundException
import kotlin.time.Clock

class VehicleTransaction(
    private val database: UsadDatabase,
    private val vehicleDao: VehicleDao,
    private val userDataDao: UserDataDao,
    private val maintenanceDao: MaintenanceDao,
    private val odometerHistoryDao: OdometerHistoryDao
) {
    suspend fun saveVehicleANdMaintenanceAndSetActive(
        vehicle: VehicleEntity,
        maintenanceModelList: List<MaintenanceModel>,
        preferredUnit: DistanceUnit
    ): Long {
        return database.useWriterConnection { transactor ->
            transactor.immediateTransaction {
                val vehicleId = vehicleDao.insertVehicle(vehicle)

                val maintenanceEntityList = maintenanceModelList.map {
                    it.toEntity(vehicleId, vehicle.odometerInMeter)
                }

                maintenanceDao.insertMaintenanceList(maintenanceEntityList)

                userDataDao.updateActiveVehicleAndPreferredDistanceUnit(vehicleId, preferredUnit)

                odometerHistoryDao.insertOdometerHistory(
                    OdometerHistoryEntity(
                        vehicleId = vehicleId,
                        previousOdometerInMeters = vehicle.odometerInMeter,
                        newOdometerInMeters = vehicle.odometerInMeter,
                        reason = OdometerUpdateReason.INITIAL_READING,
                        createdAt = Clock.System.now(),
                    )
                )

                vehicleId
            }
        }
    }


    suspend fun updateVehicleOdometerAndInsertOdometerHistory(
        vehicleId: Long,
        newOdometerInMeters: Long,
        odometerUpdateReason: OdometerUpdateReason,
        installationId: String
    ) {
        return database.useWriterConnection { transactor ->
            transactor.immediateTransaction {

                val vehicle = vehicleDao.getVehicleById(
                    installationId, vehicleId
                ) ?: throw VehicleNotFoundException("Vehicle not found: $vehicleId")

                val prevOdometer = vehicle.odometerInMeter
                val newOdometer = if (odometerUpdateReason == OdometerUpdateReason.MANUAL_UPDATE) {
                    newOdometerInMeters
                } else prevOdometer + newOdometerInMeters

                vehicleDao.updateCurrentOdometerById(installationId, vehicleId, newOdometer)

                odometerHistoryDao.insertOdometerHistory(
                    OdometerHistoryEntity(
                        vehicleId = vehicleId,
                        previousOdometerInMeters = prevOdometer,
                        newOdometerInMeters = newOdometer,
                        createdAt = Clock.System.now(),
                        reason = odometerUpdateReason
                    )
                )
            }
        }
    }
}