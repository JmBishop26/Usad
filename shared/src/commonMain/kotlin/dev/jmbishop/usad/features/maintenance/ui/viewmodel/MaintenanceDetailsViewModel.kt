package dev.jmbishop.usad.features.maintenance.ui.viewmodel

import androidx.lifecycle.ViewModel
import dev.jmbishop.usad.core.common.coroutines.launchWithErrorHandling
import dev.jmbishop.usad.core.ui.state.FormSaveState
import dev.jmbishop.usad.features.maintenance.domain.usecase.DeactivateMaintenanceUseCase
import dev.jmbishop.usad.features.maintenance.domain.usecase.LoadMaintenanceDetailsUseCase
import dev.jmbishop.usad.features.maintenance.ui.state.MaintenanceDetailsUIState
import dev.jmbishop.usad.features.notification.domain.model.AppNotificationModel
import dev.jmbishop.usad.features.notification.domain.repository.AppNotificationService
import dev.jmbishop.usad.features.notification.ui.enums.NotificationType
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class MaintenanceDetailsViewModel(
    private val loadMaintenanceDetailsUseCase: LoadMaintenanceDetailsUseCase,
    private val deactivateMaintenanceUseCase: DeactivateMaintenanceUseCase,
    private val appNotificationService: AppNotificationService
) : ViewModel() {

    private val _uiState =
        MutableStateFlow<MaintenanceDetailsUIState>(MaintenanceDetailsUIState.Loading)
    val uiState = _uiState.asStateFlow()
    private val _deletionState = MutableStateFlow<FormSaveState>(FormSaveState.Idle)
    val deletionState = _deletionState.asStateFlow()

    fun loadMaintenanceDetails(
        maintenanceId: Long,
        vehicleId: Long
    ) {

        launchWithErrorHandling(
            onError = { e ->
                _uiState.update {
                    MaintenanceDetailsUIState.Error(
                        message = e.message
                            ?: "Failed to load maintenance details."
                    )
                }
            }
        ) {
            _uiState.update {
                MaintenanceDetailsUIState.Loading
            }

            loadMaintenanceDetailsUseCase(
                maintenanceId = maintenanceId,
                vehicleId = vehicleId
            ).collect { data ->
                _uiState.update {
                    MaintenanceDetailsUIState.Success(
                        maintenanceWithRecordModel = data.maintenanceWithRecordsModel,
                        maintenanceItemModel = data.maintenanceItemModel,
                        preferredDistanceUnit = data.preferredDistanceUnit,
                        currentOdometer = data.currentOdometer
                    )
                }
            }
        }
    }

    fun sendTestNotification() {
        appNotificationService.sendNotification(
            AppNotificationModel(
                id = 1,
                title = "Usad",
                message = "Your notifications are working!",
                maintenanceId = 1,
                type = NotificationType.WARNING,
                vehicleId = 1
            )
        )
    }

    fun deleteMaintenance(
        maintenanceId: Long,
        vehicleId: Long
    ) {
        launchWithErrorHandling(
            onError = { error ->
                _deletionState.update {
                    FormSaveState.Error(
                        message = error.message ?: "Failed to delete maintenance."
                    )
                }
            }
        ) {
            _deletionState.update {
                FormSaveState.Loading
            }

            val rowsAffected = deactivateMaintenanceUseCase(
                maintenanceId = maintenanceId,
                vehicleId = vehicleId
            )

            if (rowsAffected <= 0) {
                error("Maintenance not found or already deleted.")
            }

            _deletionState.update {
                FormSaveState.Success
            }
        }
    }

    fun onDeletionHandled() {
        _deletionState.update {
            FormSaveState.Idle
        }
    }
}