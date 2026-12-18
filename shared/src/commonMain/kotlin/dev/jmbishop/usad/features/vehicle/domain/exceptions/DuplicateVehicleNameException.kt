package dev.jmbishop.usad.features.vehicle.domain.exceptions

class DuplicateVehicleNameException(
    message: String = "Vehicle name already exists"
) : Exception(message)