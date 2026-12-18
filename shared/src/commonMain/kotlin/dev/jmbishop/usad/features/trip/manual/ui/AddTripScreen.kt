package dev.jmbishop.usad.features.trip.manual.ui

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Dashboard
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import dev.jmbishop.usad.core.ui.components.UsadButton
import dev.jmbishop.usad.core.ui.components.UsadButtonType
import dev.jmbishop.usad.core.ui.components.UsadErrorScreen
import dev.jmbishop.usad.core.ui.components.UsadLoadingScreen
import dev.jmbishop.usad.core.ui.components.UsadSuccessScreen
import dev.jmbishop.usad.core.ui.state.FormSaveState
import dev.jmbishop.usad.features.trip.manual.ui.components.AddTripComponent
import org.koin.compose.viewmodel.koinViewModel

@Composable
fun AddTripScreen(
    vehicleId: Long,
    modifier: Modifier = Modifier,
    navigateToDashboard: () -> Unit,
    onBottomBarVisibilityChange: (Boolean) -> Unit,
    onTopBarVisibilityChange: (Boolean) -> Unit,
) {
    val viewModel: AddTripViewModel = koinViewModel<AddTripViewModel>()
    val state by viewModel.uiState.collectAsState()
    val tripState = state.formSaveState

    LaunchedEffect(tripState) {
        val isVisible = tripState != FormSaveState.Success

        onTopBarVisibilityChange(isVisible)
        onBottomBarVisibilityChange(isVisible)
    }


    when (tripState) {
        is FormSaveState.Error -> {
            UsadErrorScreen(
                message = tripState.message,
                onRetry = { viewModel.onSaveChanges(vehicleId) },
                secondaryAction = {
                    UsadButton(
                        text = "Go to Dashboard",
                        onClick = navigateToDashboard,
                        type = UsadButtonType.OUTLINED,
                        textStyle = MaterialTheme.typography.labelMedium,
                        leadingIcon = {
                            Icon(
                                imageVector = Icons.Default.Dashboard,
                                contentDescription = null
                            )
                        }
                    )
                }
            )
        }

        FormSaveState.Idle -> {
            AddTripComponent(
                modifier = modifier,
                vehicleId = vehicleId,
                onDistanceTraveledChange = { viewModel.onDistanceTraveledChange(it) },
                onNotesChange = { viewModel.onNotesChange(it) },
                onSaveButtonClick = { viewModel.onSaveChanges(vehicleId) },
                preferredDistanceUnit = state.preferredDistanceUnit,
                state = state
            )
        }

        FormSaveState.Loading -> {
            UsadLoadingScreen(
                heading = "Saving Trip",
                message = "Saving your trip details..."
            )
        }

        FormSaveState.Success -> {
            UsadSuccessScreen(
                isVisible = tripState == FormSaveState.Success,
                onPrimaryAction = navigateToDashboard,
                title = "Trip Saved!",
                message = "Your trip details have been successfully saved."
            )
        }
    }

}