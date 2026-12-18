package dev.jmbishop.usad.features.vehicle.data.local.seed

import dev.jmbishop.usad.features.vehicle.data.local.dao.VehicleTypeDao
import dev.jmbishop.usad.features.vehicle.data.local.entity.VehicleTypeEntity
import dev.jmbishop.usad.features.vehicle.domain.enums.VehicleType

object VehicleTypeSeeder {

    suspend fun seedIfEmpty(dao: VehicleTypeDao) {
        if (dao.count() > 0) return

        val vehicleTypes = listOf(
            VehicleTypeEntity(
                type = VehicleType.MOTORCYCLE,
                name = "Motorcycle",
                isActive = true
            ),
            VehicleTypeEntity(
                type = VehicleType.CAR,
                name = "Car",
                isActive = true
            ),
            VehicleTypeEntity(
                type = VehicleType.TRUCK,
                name = "Truck",
                isActive = true
            ),
            VehicleTypeEntity(
                type = VehicleType.OTHER,
                name = "Other",
                isActive = true
            )
        )

        println("VehicleTypeSeeder: Inserting default vehicle types")
        dao.insertAll(vehicleTypes)
        println("VehicleTypeSeeder: Insert completed")

    }
}