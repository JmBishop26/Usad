package dev.jmbishop.usad.features.vehicle.create.ui.enums

enum class AddVehicleStep(
    val step: Int, val label: String
) {
    VEHICLE(1, "Vehicle"),
    ODOMETER(2, "Odometer"),
    MAINTENANCE(3, "Maintenance")
}