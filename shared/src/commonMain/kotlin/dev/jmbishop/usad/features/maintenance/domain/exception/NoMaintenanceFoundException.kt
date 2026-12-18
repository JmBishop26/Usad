package dev.jmbishop.usad.features.maintenance.domain.exception

class NoMaintenanceFoundException(
    message: String = "Maintenance Item Not Found"
) : Exception(message)