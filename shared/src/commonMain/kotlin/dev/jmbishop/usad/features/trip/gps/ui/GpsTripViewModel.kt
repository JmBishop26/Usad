package dev.jmbishop.usad.features.trip.gps.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dev.jmbishop.usad.core.common.coroutines.launchWithErrorHandling
import dev.jmbishop.usad.core.common.util.DateTimeFormats
import dev.jmbishop.usad.core.common.util.format
import dev.jmbishop.usad.core.common.util.meterToUnitPh
import dev.jmbishop.usad.core.common.util.toDurationClockLabel
import dev.jmbishop.usad.core.common.util.toOneDecimalPlace
import dev.jmbishop.usad.core.domain.repository.UserDataRepository
import dev.jmbishop.usad.features.trip.domain.model.LocationPointModel
import dev.jmbishop.usad.features.trip.domain.repository.LocationDataSource
import dev.jmbishop.usad.features.trip.gps.ui.state.GpsTripSummaryNavigationData
import dev.jmbishop.usad.features.trip.gps.ui.state.GpsTripUIState
import dev.jmbishop.usad.features.vehicle.domain.enums.DistanceUnit
import dev.jmbishop.usad.features.vehicle.domain.enums.DistanceUnit.KM
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlin.math.PI
import kotlin.math.atan2
import kotlin.math.cos
import kotlin.math.sin
import kotlin.math.sqrt
import kotlin.time.Clock
import kotlin.time.Duration.Companion.milliseconds

class GpsTripViewModel(
    private val locationDataSource: LocationDataSource,
    private val userDataRepository: UserDataRepository,
) : ViewModel() {
    companion object {
        private const val SPEED_SMOOTHING_WINDOW_SIZE = 4
        private const val STATIONARY_SPEED_THRESHOLD_MPS = 0.6
        private const val STATIONARY_DISTANCE_THRESHOLD_METERS = 2.0
        private const val SPEED_STALE_TIMEOUT_MILLIS = 6_000L
    }


    private val _uiState = MutableStateFlow(
        GpsTripUIState(
            startedAtDate = Clock.System.now().format(DateTimeFormats.FULL_DATE)
        )
    )
    val uiState = _uiState.asStateFlow()

    private var preferredDistanceUnit: DistanceUnit = KM
    private var elapsedRunningMillis: Long = 0L
    private var lastResumedAtMillis: Long = Clock.System.now().toEpochMilliseconds()
    private var totalDistanceMeters: Double = 0.0
    private var currentSpeedMps: Double = 0.0
    private var previousLocation: LocationPointModel? = null
    private var startedAtEpochMillis: Long = Clock.System.now().toEpochMilliseconds()
    private var lastLocationTimestampMillis: Long = 0L
    private val recentSpeedSamplesMps = ArrayDeque<Double>()

    private var durationTickerJob: Job? = null
    private var locationUpdatesJob: Job? = null

    init {
        loadPreferredDistanceUnit()
    }

    fun onStartTripTracking() {
        if (_uiState.value.isTripStarted) return
        if (!locationDataSource.isLocationServiceEnabled()) {
            _uiState.update {
                it.copy(
                    errorMessage = "Location is turned off. Please enable it to start GPS tracking."
                )
            }
            return
        }

        val now = Clock.System.now().toEpochMilliseconds()
        startedAtEpochMillis = now
        lastResumedAtMillis = now
        lastLocationTimestampMillis = now
        recentSpeedSamplesMps.clear()
        locationDataSource.onTripTrackingActiveChanged(isActive = true)

        _uiState.update {
            it.copy(
                isTripStarted = true,
                isPaused = false,
                errorMessage = null
            )
        }

        startDurationTicker()
        startLocationUpdates()
    }

    fun onPauseResumeTracking() {
        if (!_uiState.value.isTripStarted) return

        val paused = _uiState.value.isPaused
        if (paused) {
            resumeTracking()
        } else {
            pauseTracking()
        }
    }

    fun onEndTripRequested() {
        if (!_uiState.value.isTripStarted) return

        _uiState.update {
            it.copy(
                showEndTripConfirmation = true,
                showBackNavigationConfirmation = false
            )
        }
    }

    fun onBackRequested() {
        val state = _uiState.value
        if (!state.isTripStarted) {
            _uiState.update {
                it.copy(pendingBackNavigation = true)
            }
            return
        }

        _uiState.update {
            it.copy(
                showBackNavigationConfirmation = true,
                showEndTripConfirmation = false
            )
        }
    }

    fun dismissBackNavigationConfirmation() {
        _uiState.update {
            it.copy(showBackNavigationConfirmation = false)
        }
    }

    fun confirmBackNavigation() {
        _uiState.update {
            it.copy(
                showBackNavigationConfirmation = false,
                pendingBackNavigation = true
            )
        }
    }

    fun onBackNavigationHandled() {
        _uiState.update {
            it.copy(pendingBackNavigation = false)
        }
    }

    fun dismissEndTripConfirmation() {
        _uiState.update {
            it.copy(showEndTripConfirmation = false)
        }
    }

    fun confirmEndTrip() {
        if (!_uiState.value.isTripStarted) return

        pauseTracking()
        locationDataSource.onTripTrackingActiveChanged(isActive = false)

        val endedAtEpochMillis = Clock.System.now().toEpochMilliseconds()
        val durationMillis = elapsedRunningMillis
        val averageSpeedMps = if (durationMillis > 0L) {
            totalDistanceMeters / (durationMillis.toDouble() / 1_000.0)
        } else {
            0.0
        }

        _uiState.update {
            it.copy(
                showEndTripConfirmation = false,
                pendingSummaryNavigationData = GpsTripSummaryNavigationData(
                    distanceInMeters = totalDistanceMeters.toLong(),
                    durationMillis = durationMillis,
                    averageSpeedMps = averageSpeedMps,
                    startedAtEpochMillis = startedAtEpochMillis,
                    endedAtEpochMillis = endedAtEpochMillis,
                    preferredDistanceUnitName = preferredDistanceUnit.name,
                )
            )
        }
    }

    fun onSummaryNavigationHandled() {
        _uiState.update {
            it.copy(pendingSummaryNavigationData = null)
        }
    }

    private fun loadPreferredDistanceUnit() {
        launchWithErrorHandling(onError = {}) {
            val unit = userDataRepository.getUserData()?.preferredDistanceUnit ?: KM
            preferredDistanceUnit = unit
            updateMetricsUi()
        }
    }

    private fun pauseTracking() {
        elapsedRunningMillis = getElapsedDurationMillis()
        currentSpeedMps = 0.0
        previousLocation = null
        recentSpeedSamplesMps.clear()

        locationUpdatesJob?.cancel()
        locationUpdatesJob = null

        _uiState.update {
            it.copy(
                isPaused = true,
                errorMessage = null
            )
        }
        updateMetricsUi()
    }

    private fun resumeTracking() {
        if (!locationDataSource.isLocationServiceEnabled()) {
            _uiState.update {
                it.copy(
                    isPaused = true,
                    errorMessage = "Location is turned off. Please enable it to resume GPS tracking."
                )
            }
            return
        }

        lastResumedAtMillis = Clock.System.now().toEpochMilliseconds()
        lastLocationTimestampMillis = lastResumedAtMillis
        recentSpeedSamplesMps.clear()

        _uiState.update {
            it.copy(
                isPaused = false,
                errorMessage = null
            )
        }

        startLocationUpdates()
    }

    private fun startDurationTicker() {
        durationTickerJob?.cancel()

        durationTickerJob = viewModelScope.launch {
            while (true) {
                try {
                    updateMetricsUi()
                    delay(1_000L.milliseconds)
                } catch (cancellationException: CancellationException) {
                    throw cancellationException
                } catch (_: Exception) {
                    // ignored
                }
            }
        }
    }

    private fun startLocationUpdates() {
        val state = _uiState.value
        if (!state.isTripStarted || state.isPaused) return

        locationUpdatesJob?.cancel()
        locationUpdatesJob = viewModelScope.launch {
            try {
                locationDataSource.getLocationUpdates().collect { location ->
                    processLocationPoint(location)
                }
            } catch (cancellationException: CancellationException) {
                throw cancellationException
            } catch (exception: Exception) {
                _uiState.update {
                    it.copy(
                        isPaused = true,
                        errorMessage = exception.message ?: "Unable to update GPS location."
                    )
                }
            }
        }
    }

    private fun processLocationPoint(currentLocation: LocationPointModel) {
        lastLocationTimestampMillis = currentLocation.timestamp
        val previous = previousLocation
        if (previous != null) {
            val segmentDistanceMeters = calculateDistanceMeters(
                start = previous,
                end = currentLocation
            )
            totalDistanceMeters += segmentDistanceMeters

            val deltaMillis = (currentLocation.timestamp - previous.timestamp).coerceAtLeast(1L)
            val computedSpeedMps = (segmentDistanceMeters / deltaMillis.toDouble()) * 1_000.0
            val rawSpeedMps = maxOf(
                currentLocation.speedMps.toDouble(),
                computedSpeedMps
            )

            val isLikelyStationary =
                rawSpeedMps < STATIONARY_SPEED_THRESHOLD_MPS &&
                        segmentDistanceMeters < STATIONARY_DISTANCE_THRESHOLD_METERS

            val speedForSmoothing = if (isLikelyStationary) {
                0.0
            } else {
                rawSpeedMps
            }

            addSpeedSample(speedForSmoothing)
            currentSpeedMps = getSmoothedSpeedMps()
        }
        previousLocation = currentLocation
        updateMetricsUi()
    }

    private fun updateMetricsUi() {
        val elapsed = getElapsedDurationMillis()
        val nowMillis = Clock.System.now().toEpochMilliseconds()
        val staleDurationMillis = nowMillis - lastLocationTimestampMillis
        val displaySpeedMps = if (
            lastLocationTimestampMillis > 0L &&
            staleDurationMillis >= SPEED_STALE_TIMEOUT_MILLIS
        ) {
            recentSpeedSamplesMps.clear()
            0.0
        } else {
            currentSpeedMps
        }
        val convertedSpeed = displaySpeedMps.meterToUnitPh(preferredDistanceUnit)
        val distanceInPreferredUnit = when (preferredDistanceUnit) {
            DistanceUnit.KM -> totalDistanceMeters / 1_000.0
            DistanceUnit.MI -> totalDistanceMeters / 1_609.344
        }

        _uiState.update {
            it.copy(
                preferredDistanceUnit = preferredDistanceUnit,
                durationLabel = elapsed.toDurationClockLabel(),
                distanceLabel = "${distanceInPreferredUnit.toOneDecimalPlace()} ${
                    preferredDistanceUnit.name.lowercase()
                }",
                currentSpeedLabel = "${convertedSpeed.toOneDecimalPlace()} ${preferredDistanceUnit.speedUnit}",
            )
        }
    }

    private fun addSpeedSample(speedMps: Double) {
        recentSpeedSamplesMps.addLast(speedMps)
        while (recentSpeedSamplesMps.size > SPEED_SMOOTHING_WINDOW_SIZE) {
            recentSpeedSamplesMps.removeFirst()
        }
    }

    private fun getSmoothedSpeedMps(): Double {
        if (recentSpeedSamplesMps.isEmpty()) return 0.0

        return recentSpeedSamplesMps.average()
    }

    private fun getElapsedDurationMillis(): Long {
        val state = _uiState.value
        return if (!state.isTripStarted || state.isPaused) {
            elapsedRunningMillis
        } else {
            elapsedRunningMillis + (Clock.System.now().toEpochMilliseconds() - lastResumedAtMillis)
        }
    }

    private fun calculateDistanceMeters(
        start: LocationPointModel,
        end: LocationPointModel
    ): Double {
        val earthRadiusMeters = 6_371_000.0
        val startLatRadians = start.latitude.toRadians()
        val endLatRadians = end.latitude.toRadians()
        val deltaLat = endLatRadians - startLatRadians
        val deltaLng = (end.longitude - start.longitude).toRadians()

        val a = sin(deltaLat / 2.0) * sin(deltaLat / 2.0) +
                cos(startLatRadians) * cos(endLatRadians) *
                sin(deltaLng / 2.0) * sin(deltaLng / 2.0)
        val c = 2.0 * atan2(sqrt(a), sqrt(1.0 - a))
        return earthRadiusMeters * c
    }

    private fun Double.toRadians(): Double = this * (PI / 180.0)

    override fun onCleared() {
        locationDataSource.onTripTrackingActiveChanged(isActive = false)
        durationTickerJob?.cancel()
        locationUpdatesJob?.cancel()
        super.onCleared()
    }
}