package dev.jmbishop.usad.features.vehicle.domain.exceptions

class VehicleNotFoundException(
    message: String = "Vehicle not found."
) : Exception(message)