package dev.jmbishop.usad.core.navigation

import kotlinx.serialization.Serializable

sealed interface Route {
    val title: String

    @Serializable
    data object Welcome : Route {
        override val title = "Welcome"
    }

    @Serializable
    data object Dashboard : Route {
        override val title = "Dashboard"
    }

    @Serializable
    data object Vehicle : Route {
        override val title = "Vehicles"
    }

    @Serializable
    data object AddVehicle : Route {
        override val title = "Add Vehicle"
    }


    @Serializable
    data class AdjustOdometer(
        val vehicleId: Long,
    ) : Route {
        override val title = "Adjust Odometer"

        companion object {
            const val TITLE = "Adjust Odometer"
        }
    }

    @Serializable
    data class Maintenance(
        val vehicleId: Long,
    ) : Route {
        override val title = "Maintenance"

        companion object {
            const val TITLE = "Maintenance"
        }
    }

    @Serializable
    data class MaintenanceDetails(
        val vehicleId: Long,
        val maintenanceId: Long,
    ) : Route {
        override val title = "Maintenance Details"

        companion object {
            const val TITLE = "Maintenance Details"
        }
    }

    @Serializable
    data object Splash : Route {
        override val title = ""
    }

    @Serializable
    data class Trip(
        val vehicleId: Long
    ) : Route {
        override val title = "Trips"

        companion object {
            const val TITLE = "Trips"
        }
    }

    @Serializable
    data object Settings : Route {
        override val title = "Settings"
    }

    @Serializable
    data class AddTrip(
        val vehicleId: Long
    ) : Route {
        override val title = "Add Trip"

        companion object {
            const val TITLE = "Add Trip"
        }
    }

    @Serializable
    data class GpsTrip(
        val vehicleId: Long,
    ) : Route {
        override val title = "GPS Tracking"

        companion object {
            const val TITLE = "GPS Tracking"
        }
    }

    @Serializable
    data class GpsTripSummary(
        val vehicleId: Long,
        val distanceInMeters: Long,
        val durationMillis: Long,
        val averageSpeedMps: Double,
        val startedAtEpochMillis: Long,
        val endedAtEpochMillis: Long,
        val preferredDistanceUnitName: String,
    ) : Route {
        override val title = "Trip Summary"

        companion object {
            const val TITLE = "Trip Summary"
        }
    }

    @Serializable
    data class AddMaintenance(
        val vehicleId: Long,
    ) : Route {
        override val title = "Add Maintenance"

        companion object {
            const val TITLE = "Add Maintenance"
        }
    }

    @Serializable
    data object AboutAppScreen : Route {
        override val title = "About this app"
    }


    // Navigation action, not a screen destination
    data object Back : Route {
        override val title = ""
    }
}