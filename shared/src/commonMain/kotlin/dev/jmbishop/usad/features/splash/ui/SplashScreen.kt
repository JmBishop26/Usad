package dev.jmbishop.usad.features.splash.ui

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import dev.jmbishop.usad.features.splash.ui.state.SplashUIState
import kotlinx.coroutines.delay
import org.koin.compose.viewmodel.koinViewModel
import kotlin.time.Duration.Companion.milliseconds

@Composable
fun SplashScreen(
    onNavigateWelcome: () -> Unit,
    onNavigateDashboard: () -> Unit
) {
    val viewModel : SplashViewModel = koinViewModel<SplashViewModel>()
    val uiState by viewModel.uiState.collectAsState()
    var visible by remember { mutableStateOf(false) }

    LaunchedEffect(uiState) {
        when (uiState) {
            SplashUIState.Loading -> {
                visible = true
            }
            SplashUIState.NavigateToWelcome -> exitSplashAndNavigate(
                onSplashFinished = { visible = false },
                onNavigate = onNavigateWelcome
            )
            SplashUIState.NavigateToDashboard -> exitSplashAndNavigate(
                onSplashFinished = { visible = false },
                onNavigate = onNavigateDashboard
            )
        }
    }
    SplashComponent(visible = visible)
}

private suspend fun exitSplashAndNavigate(
    onSplashFinished: () -> Unit,
    onNavigate: () -> Unit
){
    delay(1_500.milliseconds)
    onSplashFinished()
    delay(500.milliseconds)
    onNavigate()
}