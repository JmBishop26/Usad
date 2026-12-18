package dev.jmbishop.usad.features.vehicle.adjust_odometer.ui

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import dev.jmbishop.usad.core.ui.components.UsadErrorScreen
import dev.jmbishop.usad.core.ui.components.UsadLoadingScreen
import dev.jmbishop.usad.core.ui.components.UsadSuccessScreen
import dev.jmbishop.usad.core.ui.state.FormSaveState
import dev.jmbishop.usad.features.vehicle.adjust_odometer.ui.components.AdjustOdometerComponent
import org.koin.compose.viewmodel.koinViewModel

@Composable
fun AdjustOdometerScreen(
    modifier: Modifier,
    vehicleId: Long,
    onSuccessClick: () -> Unit,
    onBottomBarVisibilityChange: (Boolean) -> Unit,
    onTopBarVisibilityChange: (Boolean) -> Unit,
) {

    val viewModel: AdjustOdometerViewModel = koinViewModel<AdjustOdometerViewModel>()

    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    LaunchedEffect(vehicleId) {
        viewModel.loadVehicleDataById(vehicleId)
    }

    LaunchedEffect(uiState.formSaveState) {
        val isBarVisible = uiState.formSaveState != FormSaveState.Success

        onTopBarVisibilityChange(isBarVisible)
        onBottomBarVisibilityChange(isBarVisible)
    }

    when (val formSaveState = uiState.formSaveState) {
        is FormSaveState.Error -> UsadErrorScreen(
            onRetry = { viewModel.saveAdjustedOdometer(vehicleId) },
            message = formSaveState.message
        )

        FormSaveState.Idle -> {
            AdjustOdometerComponent(
                modifier = modifier,
                uiState = uiState,
                onRetryDataLoad = { viewModel.loadVehicleDataById(vehicleId) },
                onOdometerChange = { viewModel.onOdometerReadingChange(it) },
                onSaveClick = { viewModel.saveAdjustedOdometer(vehicleId) }
            )
        }

        FormSaveState.Loading -> UsadLoadingScreen(
            heading = "Saving Odometer",
            message = "Saving your new vehicle odometer..."
        )

        FormSaveState.Success -> UsadSuccessScreen(
            title = "Odometer Updated!",
            message = "Your vehicle's odometer reading has been successfully update",
            onPrimaryAction = onSuccessClick
        )
    }
}