package dev.jmbishop.usad.features.vehicle.domain.exceptions

class NoVehicleFoundException(
    message: String = "No existing vehicles found"
) : Exception(message)