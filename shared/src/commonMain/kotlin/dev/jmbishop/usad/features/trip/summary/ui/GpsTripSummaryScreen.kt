package dev.jmbishop.usad.features.trip.summary.ui

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import dev.jmbishop.usad.core.common.util.DateTimeFormats
import dev.jmbishop.usad.core.common.util.format
import dev.jmbishop.usad.core.common.util.meterToUnitPh
import dev.jmbishop.usad.core.common.util.toDisplayDuration
import dev.jmbishop.usad.core.common.util.toFormattedDistanceWithConversion
import dev.jmbishop.usad.core.common.util.toOneDecimalPlace
import dev.jmbishop.usad.core.ui.components.UsadInfoBanner
import dev.jmbishop.usad.core.ui.components.UsadLoadingScreen
import dev.jmbishop.usad.core.ui.components.UsadSuccessScreen
import dev.jmbishop.usad.core.ui.enums.BackgroundType
import dev.jmbishop.usad.core.ui.enums.InfoBannerType
import dev.jmbishop.usad.core.ui.state.FormSaveState
import dev.jmbishop.usad.features.trip.summary.ui.component.GpsTripSummaryComponent
import dev.jmbishop.usad.features.vehicle.domain.enums.DistanceUnit
import org.koin.compose.viewmodel.koinViewModel
import kotlin.time.Duration.Companion.milliseconds
import kotlin.time.Instant

@Composable
fun GpsTripSummaryScreen(
    modifier: Modifier,
    vehicleId: Long,
    distanceInMeters: Long,
    durationMillis: Long,
    averageSpeedMps: Double,
    startedAtEpochMillis: Long,
    endedAtEpochMillis: Long,
    preferredDistanceUnitName: String,
    onTripSaved: () -> Unit,
    onBottomBarVisibilityChange: (Boolean) -> Unit,
    onTopBarVisibilityChange: (Boolean) -> Unit,
) {
    val viewModel: GpsTripSummaryViewModel = koinViewModel()
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    val preferredDistanceUnit = DistanceUnit.entries.firstOrNull {
        it.name == preferredDistanceUnitName
    } ?: DistanceUnit.KM

    LaunchedEffect(vehicleId) {
        viewModel.loadVehicleName(vehicleId)
    }

    LaunchedEffect(uiState.formSaveState) {
        val isBarVisible = uiState.formSaveState != FormSaveState.Success
        onTopBarVisibilityChange(isBarVisible)
        onBottomBarVisibilityChange(isBarVisible)
    }

    GpsTripSummaryComponent(
        modifier = modifier,
        totalDistance = distanceInMeters.toFormattedDistanceWithConversion(preferredDistanceUnit),
        duration = durationMillis.milliseconds.toDisplayDuration(),
        averageSpeed = "${
            averageSpeedMps.meterToUnitPh(preferredDistanceUnit).toOneDecimalPlace()
        } ${preferredDistanceUnit.speedUnit}",
        startTime = Instant.fromEpochMilliseconds(startedAtEpochMillis)
            .format(DateTimeFormats.TIME_12_HOUR),
        endTime = Instant.fromEpochMilliseconds(endedAtEpochMillis)
            .format(DateTimeFormats.TIME_12_HOUR),
        vehicleName = uiState.vehicleName,
        onSaveTrip = {
            viewModel.onSaveTrip(
                vehicleId = vehicleId,
                distanceInMeters = distanceInMeters,
                averageSpeedMps = averageSpeedMps,
                startedAtEpochMillis = startedAtEpochMillis,
                endedAtEpochMillis = endedAtEpochMillis
            )
        },
        isSaving = uiState.formSaveState == FormSaveState.Loading
    )

    when (val saveState = uiState.formSaveState) {
        FormSaveState.Idle -> Unit
        FormSaveState.Loading -> {
            UsadLoadingScreen(
                heading = "Saving Trip",
                message = "Saving your completed trip...",
                background = BackgroundType.OVERLAY,
                isVisible = true
            )
        }

        is FormSaveState.Error -> {
            UsadInfoBanner(
                message = saveState.message,
                type = InfoBannerType.CRITICAL
            )
        }

        FormSaveState.Success -> {
            UsadSuccessScreen(
                title = "Trip Saved",
                message = "Your completed trip has been saved to history.",
                onPrimaryAction = {
                    onTopBarVisibilityChange(true)
                    onBottomBarVisibilityChange(true)
                    viewModel.onSaveHandled()
                    onTripSaved()
                }
            )
        }
    }
}
