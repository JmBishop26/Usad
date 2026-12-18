package dev.jmbishop.usad.features.trip.domain.repository

import dev.jmbishop.usad.features.trip.domain.model.LocationPointModel
import kotlinx.coroutines.flow.Flow

interface LocationDataSource {
    fun isLocationServiceEnabled(): Boolean
    fun getLocationUpdates(): Flow<LocationPointModel>
    fun onTripTrackingActiveChanged(isActive: Boolean)
}
