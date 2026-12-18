package dev.jmbishop.usad.features.maintenance.ui.screen

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import dev.jmbishop.usad.core.ui.components.UsadButton
import dev.jmbishop.usad.core.ui.components.UsadButtonColor
import dev.jmbishop.usad.core.ui.components.UsadButtonType
import dev.jmbishop.usad.core.ui.components.UsadErrorScreen
import dev.jmbishop.usad.core.ui.components.UsadLoadingScreen
import dev.jmbishop.usad.core.ui.components.UsadSuccessScreen
import dev.jmbishop.usad.core.ui.enums.BackgroundType
import dev.jmbishop.usad.core.ui.state.FormSaveState
import dev.jmbishop.usad.features.maintenance.ui.components.ExecuteMaintenanceBottomSheet
import dev.jmbishop.usad.features.maintenance.ui.components.MaintenanceDetailsComponent
import dev.jmbishop.usad.features.maintenance.ui.state.MaintenanceDetailsUIState
import dev.jmbishop.usad.features.maintenance.ui.viewmodel.ExecuteMaintenanceViewModel
import dev.jmbishop.usad.features.maintenance.ui.viewmodel.MaintenanceDetailsViewModel
import org.koin.compose.viewmodel.koinViewModel

@Composable
fun MaintenanceDetailsScreen(
    modifier: Modifier,
    vehicleId: Long,
    maintenanceId: Long,
    onBottomBarVisibilityChange: (Boolean) -> Unit,
    onTopBarVisibilityChange: (Boolean) -> Unit,
    onMaintenanceDeleted: () -> Unit,
) {
    val maintenanceDetailsViewModel: MaintenanceDetailsViewModel = koinViewModel()
    val maintenanceDetailsUIState by maintenanceDetailsViewModel.uiState.collectAsStateWithLifecycle()
    val deletionState by maintenanceDetailsViewModel.deletionState.collectAsStateWithLifecycle()
    var showDeleteConfirmation by remember { mutableStateOf(false) }

    val executeMaintenanceViewModel: ExecuteMaintenanceViewModel = koinViewModel()
    val executeMaintenanceState by executeMaintenanceViewModel.uiState.collectAsStateWithLifecycle()

    LaunchedEffect(vehicleId, maintenanceId) {
        maintenanceDetailsViewModel.loadMaintenanceDetails(
            maintenanceId = maintenanceId,
            vehicleId = vehicleId
        )
    }

    LaunchedEffect(executeMaintenanceState.formSaveState) {
        val isSuccess = executeMaintenanceState.formSaveState is FormSaveState.Success

        onBottomBarVisibilityChange(!isSuccess)
        onTopBarVisibilityChange(!isSuccess)
    }

    LaunchedEffect(deletionState) {
        when (deletionState) {
            FormSaveState.Success -> {
                maintenanceDetailsViewModel.onDeletionHandled()
                onMaintenanceDeleted()
            }

            else -> Unit
        }
    }

    when (val state = maintenanceDetailsUIState) {
        is MaintenanceDetailsUIState.Loading -> {
            UsadLoadingScreen(
                heading = "Loading Maintenance",
                message = "Fetching your maintenance details...",
                isVisible = true
            )
        }

        is MaintenanceDetailsUIState.Success -> {
            MaintenanceDetailsComponent(
                modifier = modifier,
                state = state,
                onExecuteMaintenanceClick = { model, odometer ->
                    executeMaintenanceViewModel.openSheet(
                        maintenanceItem = model,
                        currentOdometer = odometer
                    )
                },
                onDeleteMaintenanceClick = {
                    showDeleteConfirmation = true
                },
                testNotificationSending = { maintenanceDetailsViewModel.sendTestNotification() }
            )

            when (val formSaveState = executeMaintenanceState.formSaveState) {

                FormSaveState.Loading -> {
                    UsadLoadingScreen(
                        heading = "Executing Maintenance",
                        message = "Recording maintenance changes...",
                        background = BackgroundType.SOLID,
                        isVisible = true
                    )
                }

                is FormSaveState.Error -> {
                    UsadErrorScreen(
                        message = formSaveState.message,
                        onRetry = executeMaintenanceViewModel::executeMaintenance,
                        secondaryAction = {
                            UsadButton(
                                text = "Close",
                                onClick = executeMaintenanceViewModel::dismissSheet,
                                type = UsadButtonType.OUTLINED
                            )
                        },
                        backgroundType = BackgroundType.OVERLAY
                    )
                }

                FormSaveState.Success -> UsadSuccessScreen(
                    title = "Maintenance Completed",
                    message = "Your maintenance has been completed successfully.",
                    onPrimaryAction = executeMaintenanceViewModel::dismissSheet,
                )

                FormSaveState.Idle -> {
                    if (executeMaintenanceState.isSheetVisible) {
                        executeMaintenanceState.selectedMaintenance?.let { maintenanceItem ->
                            ExecuteMaintenanceBottomSheet(
                                maintenanceName = maintenanceItem.name,
                                maintenanceInterval = maintenanceItem.interval,
                                odometerReading = executeMaintenanceState.odometerReading,
                                onOdometerChange = executeMaintenanceViewModel::onOdometerChange,
                                onConfirm = executeMaintenanceViewModel::executeMaintenance,
                                onDismiss = executeMaintenanceViewModel::dismissSheet,
                                preferredDistanceUnit = executeMaintenanceState.preferredDistanceUnit,
                                errorMessage = executeMaintenanceState.odometerReadingError,
                                isSaving = executeMaintenanceState.formSaveState == FormSaveState.Loading
                            )
                        }
                    }
                }
            }

            when (val currentDeletionState = deletionState) {
                FormSaveState.Idle,
                FormSaveState.Success -> Unit

                FormSaveState.Loading -> {
                    UsadLoadingScreen(
                        heading = "Deleting Maintenance",
                        message = "Removing maintenance item...",
                        background = BackgroundType.OVERLAY,
                        isVisible = true
                    )
                }

                is FormSaveState.Error -> {
                    UsadErrorScreen(
                        message = currentDeletionState.message,
                        onRetry = {
                            maintenanceDetailsViewModel.deleteMaintenance(
                                maintenanceId = maintenanceId,
                                vehicleId = vehicleId
                            )
                        },
                        secondaryAction = {
                            UsadButton(
                                text = "Close",
                                onClick = maintenanceDetailsViewModel::onDeletionHandled,
                                type = UsadButtonType.OUTLINED
                            )
                        },
                        backgroundType = BackgroundType.OVERLAY
                    )
                }
            }

            if (showDeleteConfirmation) {
                Dialog(
                    onDismissRequest = {
                        showDeleteConfirmation = false
                    },
                    properties = DialogProperties(
                        usePlatformDefaultWidth = false,
                        dismissOnBackPress = true,
                        dismissOnClickOutside = true
                    )
                ) {
                    Box(
                        modifier = Modifier.fillMaxSize(),
                        contentAlignment = Alignment.Center
                    ) {
                        Box(
                            modifier = Modifier
                                .fillMaxSize()
                                .background(Color.Black.copy(alpha = 0.55f))
                                .clickable(
                                    interactionSource = remember { MutableInteractionSource() },
                                    indication = null
                                ) {
                                    showDeleteConfirmation = false
                                }
                        )

                        Surface(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 24.dp),
                            shape = RoundedCornerShape(24.dp),
                            color = MaterialTheme.colorScheme.surface,
                            tonalElevation = 6.dp
                        ) {
                            Column(
                                modifier = Modifier.padding(20.dp),
                                verticalArrangement = Arrangement.spacedBy(12.dp)
                            ) {
                                Text(
                                    text = "Delete Maintenance",
                                    style = MaterialTheme.typography.titleLarge,
                                    fontWeight = FontWeight.Bold
                                )

                                Text(
                                    text = "Are you sure you want to delete this maintenance item? This action cannot be undone.",
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )

                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                                ) {
                                    UsadButton(
                                        text = "Cancel",
                                        onClick = {
                                            showDeleteConfirmation = false
                                        },
                                        type = UsadButtonType.OUTLINED,
                                        modifier = Modifier.weight(1f)
                                    )

                                    UsadButton(
                                        text = "Delete",
                                        onClick = {
                                            showDeleteConfirmation = false
                                            maintenanceDetailsViewModel.deleteMaintenance(
                                                maintenanceId = maintenanceId,
                                                vehicleId = vehicleId
                                            )
                                        },
                                        color = UsadButtonColor.ERROR,
                                        modifier = Modifier.weight(1f)
                                    )
                                }
                            }
                        }
                    }
                }
            }

        }

        is MaintenanceDetailsUIState.Error -> {
            UsadErrorScreen(
                message = state.message,
                onRetry = {
                    maintenanceDetailsViewModel.loadMaintenanceDetails(
                        maintenanceId = maintenanceId,
                        vehicleId = vehicleId
                    )
                }
            )
        }
    }
}