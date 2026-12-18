package dev.jmbishop.usad.features.trip.display.state

import dev.jmbishop.usad.features.trip.domain.enums.TripTrackingType
import dev.jmbishop.usad.features.trip.domain.model.TripModel
import dev.jmbishop.usad.features.vehicle.domain.enums.DistanceUnit

sealed interface TripUIState {

    data object Loading : TripUIState

    data class Success(
        val allTripModelList: List<TripModel>,
        val preferredDistanceUnit: DistanceUnit
    ) : TripUIState {

        val gpsTripModelList: List<TripModel>
            get() = allTripModelList.filter {
                it.trackingType == TripTrackingType.GPS
            }

        val manualTripModelList: List<TripModel>
            get() = allTripModelList.filter {
                it.trackingType == TripTrackingType.MANUAL
            }
    }

    data class Error(
        val message: String
    ) : TripUIState
}