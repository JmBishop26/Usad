package dev.jmbishop.usad.features.vehicle.display.ui

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import dev.jmbishop.usad.core.ui.components.UsadErrorScreen
import dev.jmbishop.usad.core.ui.components.UsadLoadingScreen
import dev.jmbishop.usad.features.vehicle.display.ui.components.VehicleComponent
import dev.jmbishop.usad.features.vehicle.display.ui.state.VehicleUIState
import org.koin.compose.viewmodel.koinViewModel

@Composable
fun VehicleScreen(
    modifier: Modifier,
    onAddVehicleClick: () -> Unit
) {

    val viewModel: VehicleViewModel = koinViewModel<VehicleViewModel>()
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()


    when (val state = uiState) {
        is VehicleUIState.Error -> UsadErrorScreen(
            message = state.message,
            onRetry = { viewModel.retryLoadVehicleList() }
        )

        VehicleUIState.Loading -> UsadLoadingScreen(
            heading = "Loading Vehicle",
            message = "Fetching your saved vehicles...",
        )

        is VehicleUIState.Success -> VehicleComponent(
            modifier = modifier,
            state = state,
            onAddVehicleClick = onAddVehicleClick
        )
    }

}