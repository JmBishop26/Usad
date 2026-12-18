package dev.jmbishop.usad.features.trip.summary.ui

import androidx.lifecycle.ViewModel
import dev.jmbishop.usad.core.common.coroutines.launchWithErrorHandling
import dev.jmbishop.usad.core.domain.repository.UserDataRepository
import dev.jmbishop.usad.core.ui.state.FormSaveState
import dev.jmbishop.usad.features.notification.ui.viewmodel.NotificationViewModel
import dev.jmbishop.usad.features.trip.domain.usecase.AddGpsTripUseCase
import dev.jmbishop.usad.features.trip.summary.ui.state.GpsTripSummaryUIState
import dev.jmbishop.usad.features.vehicle.domain.repository.VehicleRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlin.time.Instant

class GpsTripSummaryViewModel(
    private val userDataRepository: UserDataRepository,
    private val vehicleRepository: VehicleRepository,
    private val addGpsTripUseCase: AddGpsTripUseCase,
    private val notificationViewModel: NotificationViewModel,
) : ViewModel() {

    private val _uiState = MutableStateFlow(GpsTripSummaryUIState())
    val uiState = _uiState.asStateFlow()

    fun loadVehicleName(vehicleId: Long) {
        launchWithErrorHandling(onError = {}) {
            val userData = userDataRepository.getUserData() ?: return@launchWithErrorHandling

            val vehicleName = vehicleRepository.getVehicleById(
                installationId = userData.installationId,
                vehicleId = vehicleId
            )?.vehicleName ?: return@launchWithErrorHandling

            _uiState.update {
                it.copy(vehicleName = vehicleName)
            }
        }
    }

    fun onSaveTrip(
        vehicleId: Long,
        distanceInMeters: Long,
        averageSpeedMps: Double,
        startedAtEpochMillis: Long,
        endedAtEpochMillis: Long,
    ) {
        if (_uiState.value.formSaveState == FormSaveState.Loading) return

        launchWithErrorHandling(
            onError = { error ->
                _uiState.update {
                    it.copy(
                        formSaveState = FormSaveState.Error(
                            message = error.message ?: "Failed to save trip."
                        )
                    )
                }
            }
        ) {
            _uiState.update {
                it.copy(formSaveState = FormSaveState.Loading)
            }

            val notifications = addGpsTripUseCase(
                vehicleId = vehicleId,
                distanceInMeters = distanceInMeters,
                averageSpeedMps = averageSpeedMps,
                startedAt = Instant.fromEpochMilliseconds(startedAtEpochMillis),
                endedAt = Instant.fromEpochMilliseconds(endedAtEpochMillis),
            )

            notificationViewModel.showNotifications(notifications)

            _uiState.update {
                it.copy(formSaveState = FormSaveState.Success)
            }
        }
    }

    fun onSaveHandled() {
        _uiState.update {
            it.copy(formSaveState = FormSaveState.Idle)
        }
    }
}
