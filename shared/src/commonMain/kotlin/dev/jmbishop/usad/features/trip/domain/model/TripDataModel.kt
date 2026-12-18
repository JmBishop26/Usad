package dev.jmbishop.usad.features.trip.domain.model

import dev.jmbishop.usad.features.vehicle.domain.enums.DistanceUnit

data class TripUIDataModel(
    val tripModelList: List<TripModel>,
    val preferredDistanceUnit: DistanceUnit
)