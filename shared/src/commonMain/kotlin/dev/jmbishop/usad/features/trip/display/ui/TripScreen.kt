package dev.jmbishop.usad.features.trip.display.ui

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import dev.jmbishop.usad.core.ui.components.UsadErrorScreen
import dev.jmbishop.usad.core.ui.components.UsadLoadingScreen
import dev.jmbishop.usad.features.trip.display.state.TripUIState
import dev.jmbishop.usad.features.trip.display.ui.components.TripComponent
import org.koin.compose.viewmodel.koinViewModel

@Composable
fun TripScreen(
    modifier: Modifier,
    onStartTripClick: (Boolean) -> Unit,
) {

    val viewModel: TripViewModel = koinViewModel<TripViewModel>()
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    when (val state = uiState) {
        is TripUIState.Loading -> UsadLoadingScreen(
            message = "Fetching your trip history...",
            heading = "Loading Trips",
        )

        is TripUIState.Success -> TripComponent(
            modifier = modifier,
            state = state,
            onStartTripClick = onStartTripClick
        )

        is TripUIState.Error -> {
            UsadErrorScreen(
                message = state.message,
                onRetry = viewModel::onRetry,
                modifier = modifier
            )
        }
    }
}