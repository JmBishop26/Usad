package dev.jmbishop.usad.features.vehicle.create.ui

import androidx.compose.foundation.layout.fillMaxWidth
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
import dev.jmbishop.usad.features.vehicle.create.ui.components.AddVehicleComponent
import org.koin.compose.viewmodel.koinViewModel

@Composable
fun AddVehicleScreen(
    modifier: Modifier,
    onSuccessSaveNavigation: () -> Unit,
    onBottomBarVisibilityChange: (Boolean) -> Unit,
    onTopBarVisibilityChange: (Boolean) -> Unit,
    onBackClick: () -> Unit
) {
    val viewModel: AddVehicleViewModel = koinViewModel<AddVehicleViewModel>()
    val state by viewModel.uiState.collectAsState()

    val formSaveState = state.formSaveState

    LaunchedEffect(formSaveState) {
        val isBarVisible = formSaveState == FormSaveState.Idle

        onTopBarVisibilityChange(isBarVisible)
        onBottomBarVisibilityChange(isBarVisible)
    }


    when (formSaveState) {
        is FormSaveState.Error -> {
            UsadErrorScreen(
                message = formSaveState.message,
                onRetry = { viewModel.onNext() },
                secondaryAction = {
                    UsadButton(
                        text = "Go Back",
                        onClick = onBackClick,
                        type = UsadButtonType.TEXT,
                        modifier = Modifier.fillMaxWidth(),
                        textStyle = MaterialTheme.typography.labelMedium,
                    )
                }
            )
        }

        FormSaveState.Idle -> AddVehicleComponent(modifier = modifier, viewModel = viewModel)
        FormSaveState.Loading -> {
            UsadLoadingScreen(
                message = "Adding your vehicle to your garage...",
                heading = "Saving Vehicle"
            )
        }

        FormSaveState.Success -> {
            UsadSuccessScreen(
                title = "Vehicle Added!",
                message = "Your vehicle has been successfully added to your garage.",
                onPrimaryAction = onSuccessSaveNavigation,
            )
        }
    }


}