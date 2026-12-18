package dev.jmbishop.usad.features.location.data.repository_impl

import android.Manifest
import android.annotation.SuppressLint
import android.content.Context
import android.content.pm.PackageManager
import android.location.Location
import android.location.LocationManager
import android.os.Looper
import androidx.core.content.ContextCompat
import androidx.core.location.LocationManagerCompat
import com.google.android.gms.location.FusedLocationProviderClient
import com.google.android.gms.location.LocationAvailability
import com.google.android.gms.location.LocationCallback
import com.google.android.gms.location.LocationRequest
import com.google.android.gms.location.LocationResult
import com.google.android.gms.location.LocationServices
import com.google.android.gms.location.Priority
import dev.jmbishop.usad.features.trip.domain.model.LocationPointModel
import dev.jmbishop.usad.features.trip.domain.repository.LocationDataSource
import dev.jmbishop.usad.features.trip.gps.service.TripTrackingForegroundService
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow

class AndroidLocationDataSource(
    private val context: Context
) : LocationDataSource {
    private val fusedLocationClient: FusedLocationProviderClient =
        LocationServices.getFusedLocationProviderClient(context)

    private val locationRequest = LocationRequest.Builder(
        Priority.PRIORITY_HIGH_ACCURACY,
        1_000L
    )
        .setMinUpdateIntervalMillis(1_000L)
        .setMinUpdateDistanceMeters(5f)
        .build()

    override fun isLocationServiceEnabled(): Boolean {
        val locationManager =
            context.getSystemService(Context.LOCATION_SERVICE) as? LocationManager ?: return false

        return LocationManagerCompat.isLocationEnabled(locationManager)
    }

    @SuppressLint("MissingPermission")
    override fun getLocationUpdates(): Flow<LocationPointModel> = callbackFlow {
        val hasFineLocation =
            ContextCompat.checkSelfPermission(
                context,
                Manifest.permission.ACCESS_FINE_LOCATION
            ) == PackageManager.PERMISSION_GRANTED

        if (!hasFineLocation) {
            close(SecurityException("Precise location permission is required."))
            return@callbackFlow
        }
        if (!isLocationServiceEnabled()) {
            close(IllegalStateException("Location is turned off. Please enable it to use GPS tracking."))
            return@callbackFlow
        }

        val locationCallback = object : LocationCallback() {
            override fun onLocationAvailability(availability: LocationAvailability) {
                if (!availability.isLocationAvailable && !isLocationServiceEnabled()) {
                    close(IllegalStateException("Location was turned off. Please enable it and resume tracking."))
                }
            }

            override fun onLocationResult(result: LocationResult) {
                result.locations.forEach { location ->
                    trySend(location.toLocationPoint())
                }
            }
        }

        fusedLocationClient.requestLocationUpdates(
            locationRequest,
            locationCallback,
            Looper.getMainLooper()
        ).addOnFailureListener { exception ->
            close(exception)
        }

        awaitClose {
            fusedLocationClient.removeLocationUpdates(locationCallback)
        }
    }

    override fun onTripTrackingActiveChanged(isActive: Boolean) {
        if (isActive) {
            TripTrackingForegroundService.start(context)
        } else {
            TripTrackingForegroundService.stop(context)
        }
    }

    private fun Location.toLocationPoint() = LocationPointModel(
        latitude = latitude,
        longitude = longitude,
        accuracyMeters = if (hasAccuracy()) accuracy else Float.MAX_VALUE,
        speedMps = if (hasSpeed()) speed else 0f,
        timestamp = time
    )
}