package dev.jmbishop.usad.features.splash.ui

import androidx.lifecycle.ViewModel
import dev.jmbishop.usad.core.common.coroutines.launchWithErrorHandling
import dev.jmbishop.usad.core.data.db.DatabaseInitializer
import dev.jmbishop.usad.core.domain.repository.UserDataRepository
import dev.jmbishop.usad.features.splash.ui.state.SplashUIState
import dev.jmbishop.usad.features.vehicle.domain.repository.VehicleRepository
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlin.time.Duration.Companion.milliseconds

class SplashViewModel(
    private val databaseInitializer: DatabaseInitializer,
    private val userDataRepository: UserDataRepository,
    private val vehicleRepository: VehicleRepository,
) : ViewModel() {

    private val _uiState = MutableStateFlow<SplashUIState>(SplashUIState.Loading)
    val uiState = _uiState.asStateFlow()

    init {
        initializeApp()
    }

    private fun initializeApp() {
        launchWithErrorHandling(
            onError = { error ->
                println("Splash initialization failed: $error")
                _uiState.value = SplashUIState.NavigateToWelcome
            }
        ) {
            databaseInitializer.initialize()

            println("Splash: Database initialization completed")

            delay(2_000.milliseconds)

            _uiState.value = determineInitialDestination()
        }
    }

    private suspend fun determineInitialDestination(): SplashUIState {
        val userData = userDataRepository.getUserData()
            ?: return SplashUIState.NavigateToWelcome

        val vehicles = vehicleRepository.getVehicles(
            installationId = userData.installationId
        )

        val activeVehicle = vehicles.firstOrNull { vehicle ->
            vehicle.id == userData.activeVehicleId
        }

        if (activeVehicle != null) {
            return SplashUIState.NavigateToDashboard
        }

        val availableVehicle = vehicles.firstOrNull()
            ?: return SplashUIState.NavigateToWelcome

        userDataRepository.updateActiveVehicleId(availableVehicle.id)

        return SplashUIState.NavigateToDashboard
    }
}