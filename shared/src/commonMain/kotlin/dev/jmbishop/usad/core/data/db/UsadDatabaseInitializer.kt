package dev.jmbishop.usad.core.data.db

import dev.jmbishop.usad.features.vehicle.data.local.seed.VehicleTypeSeeder

class DatabaseInitializer(
    private val database: UsadDatabase
) {
    suspend fun initialize() {
        println("DatabaseInitializer: Starting")

        val dao = database.vehicleTypeDao()

        println("DatabaseInitializer: Checking vehicle types")

        VehicleTypeSeeder.seedIfEmpty(dao)

        println("DatabaseInitializer: Seeding finished")
    }
}