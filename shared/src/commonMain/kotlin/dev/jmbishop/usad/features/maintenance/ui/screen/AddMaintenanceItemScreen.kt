package dev.jmbishop.usad.features.maintenance.ui.screen

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import dev.jmbishop.usad.core.ui.components.UsadErrorScreen
import dev.jmbishop.usad.core.ui.components.UsadLoadingScreen
import dev.jmbishop.usad.core.ui.components.UsadSuccessScreen
import dev.jmbishop.usad.core.ui.state.FormSaveState
import dev.jmbishop.usad.features.maintenance.ui.components.AddMaintenanceComponent
import dev.jmbishop.usad.features.maintenance.ui.viewmodel.AddMaintenanceViewModel
import org.koin.compose.viewmodel.koinViewModel

@Composable
fun AddMaintenanceScreen(
    modifier: Modifier = Modifier,
    vehicleId: Long,
    onSuccessClick: () -> Unit,
    onBottomBarVisibilityChange: (Boolean) -> Unit,
    onTopBarVisibilityChange: (Boolean) -> Unit,
) {
    val viewModel: AddMaintenanceViewModel = koinViewModel()
    val state by viewModel.uiState.collectAsState()

    val formSaveState = state.formSaveState

    LaunchedEffect(formSaveState) {
        val isBarVisible = formSaveState != FormSaveState.Success

        onTopBarVisibilityChange(isBarVisible)
        onBottomBarVisibilityChange(isBarVisible)
    }

    Column(
        modifier = modifier.fillMaxSize()
    ) {
        when (formSaveState) {
            FormSaveState.Idle -> {
                AddMaintenanceComponent(
                    onSaveButtonClick = {
                        viewModel.onSaveChanges(vehicleId)
                    },
                    maintenanceItemStateList = state.maintenanceItemList,
                    onMaintenanceNameChange = { id, value ->
                        viewModel.onMaintenanceNameChange(id, value)
                    },
                    onMaintenanceIntervalChange = { id, value ->
                        viewModel.onMaintenanceIntervalChange(id, value)
                    },
                    onAddMaintenanceChange = { viewModel.onAddMaintenanceItem() },
                    onAddMaintenanceItemClick = {
                        viewModel.onAddMaintenanceItem()
                    },
                    onDeleteMaintenanceItem = { id ->
                        viewModel.onDeleteMaintenanceItem(id)
                    },
                    enableSetupLater = false,
                    preferredDistanceUnit = state.preferredDistanceUnit,
                    isFormValid = state.isFormValid
                )
            }

            FormSaveState.Loading -> {
                UsadLoadingScreen(
                    heading = "Saving Maintenance",
                    message = "Adding new maintenance schedule..."
                )
            }

            FormSaveState.Success -> {
                UsadSuccessScreen(
                    title = "Maintenance Saved!",
                    message = "Your new maintenance item has been successfully saved.",
                    onPrimaryAction = onSuccessClick
                )
            }

            is FormSaveState.Error -> {
                UsadErrorScreen(
                    onRetry = {
                        viewModel.onSaveChanges(vehicleId)
                    },
                    message = formSaveState.message
                )
            }
        }
    }
}