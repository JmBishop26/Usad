package dev.jmbishop.usad.core.ui.components

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.navigation.NavController
import androidx.navigation.NavDestination
import androidx.navigation.NavDestination.Companion.hasRoute
import androidx.navigation.compose.currentBackStackEntryAsState
import dev.jmbishop.usad.core.navigation.Route
import dev.jmbishop.usad.core.navigation.UsadNavigator
import dev.jmbishop.usad.core.ui.components.topbar.DashboardTopBar
import dev.jmbishop.usad.core.ui.components.topbar.StandardTopBar
import dev.jmbishop.usad.core.ui.state.DashboardTopBarState
import dev.jmbishop.usad.features.trip.display.ui.components.StartTripBottomSheet

@Composable
fun UsadScaffold(
    navController: NavController,
    navigator: UsadNavigator,
    dashboardTopBarState: DashboardTopBarState,
    showBottomBar: Boolean = true,
    showTopBar: Boolean = true,
    showFAB: Boolean = true,
    showStartTripBottomSheet: Boolean,
    onGpsTripBackRequested: () -> Unit,
    onStartTripClick: (Boolean) -> Unit,
    snackbarHostState: SnackbarHostState = remember { SnackbarHostState() },
    content: @Composable (PaddingValues) -> Unit,
) {
    val navBackStackEntry by navController.currentBackStackEntryAsState()

    val currentDestination = navBackStackEntry?.destination
    val validateCurrentDestination = currentDestination != null
            && currentDestination.navigationFromBottomNav()
    val validateNotSplashOrWelcome = currentDestination != null &&
            !currentDestination.hasRoute(Route.Splash::class) &&
            !currentDestination.hasRoute(Route.Welcome::class)


    val activeVehicleId = dashboardTopBarState.selectedVehicleId

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        snackbarHost = {
            SnackbarHost(
                hostState = snackbarHostState
            ) { snackbarData ->
                UsadSnackbar(snackbarData = snackbarData)
            }
        },
        topBar = {
            if (showTopBar) {
                when {
                    currentDestination.hasTopBarDropdown() -> {
                        DashboardTopBar(
                            dashboardTopBarState = dashboardTopBarState
                        )
                    }

                    validateNotSplashOrWelcome && !currentDestination.navigationFromBottomNav() -> {
                        StandardTopBar(
                            screenTitle = currentDestination.screenTitle(),
                            onBackClick = {
                                if (currentDestination.hasRoute(Route.GpsTrip::class)) {
                                    onGpsTripBackRequested()
                                } else {
                                    navigator.navigateTo(Route.Back)
                                }
                            }
                        )
                    }

                    validateCurrentDestination -> {
                        StandardTopBar(
                            screenTitle = currentDestination.screenTitle(),
                        )
                    }
                }
            }
        },
        bottomBar = {
            if (validateCurrentDestination && showBottomBar) {
                UsadBottomNavigation(
                    navController = navController,
                    currentDestination = currentDestination,
                    selectedVehicleId = dashboardTopBarState.selectedVehicleId
                )
            }
        },
        floatingActionButton = {
            if (showFAB && validateCurrentDestination) {
                FloatingActionButton(
                    onClick = { onStartTripClick(true) },
                    containerColor = MaterialTheme.colorScheme.primary,
                    contentColor = MaterialTheme.colorScheme.onPrimary,
                    shape = CircleShape
                ) {
                    Icon(
                        imageVector = Icons.Default.PlayArrow,
                        contentDescription = "Start Trip"
                    )
                }
            }
        },
        content = content
    )

    if (showStartTripBottomSheet) {
        StartTripBottomSheet(
            onDismissRequest = {
                onStartTripClick(false)
            },
            onGpsTrackingClick = {
                onStartTripClick(false)
                navigator.navigateTo(Route.GpsTrip(activeVehicleId))
            },
            onManualTrackingClick = {
                onStartTripClick(false)
                navigator.navigateTo(Route.AddTrip(activeVehicleId))
            }
        )
    }

}

private fun NavDestination.navigationFromBottomNav(): Boolean = hasRoute(Route.Dashboard::class) ||
        hasRoute(Route.Trip::class) ||
        hasRoute(Route.Maintenance::class) ||
        hasRoute(Route.Vehicle::class) ||
        hasRoute(Route.Settings::class)

private fun NavDestination?.hasTopBarDropdown() = this != null &&
        (hasRoute(Route.Dashboard::class) ||
                hasRoute(Route.Maintenance::class) ||
                hasRoute(Route.Trip::class)
                )


private fun NavDestination.screenTitle(): String =
    when {
        hasRoute(Route.Welcome::class) -> Route.Welcome.title
        hasRoute(Route.Dashboard::class) -> Route.Dashboard.title
        hasRoute(Route.Vehicle::class) -> Route.Vehicle.title
        hasRoute(Route.AdjustOdometer::class) -> Route.AdjustOdometer.TITLE
        hasRoute(Route.Maintenance::class) -> Route.Maintenance.TITLE
        hasRoute(Route.Splash::class) -> Route.Splash.title
        hasRoute(Route.Trip::class) -> Route.Trip.TITLE
        hasRoute(Route.Settings::class) -> Route.Settings.title
        hasRoute(Route.AddVehicle::class) -> Route.AddVehicle.title
        hasRoute(Route.AddTrip::class) -> Route.AddTrip.TITLE
        hasRoute(Route.AddMaintenance::class) -> Route.AddMaintenance.TITLE
        hasRoute(Route.AboutAppScreen::class) -> Route.AboutAppScreen.title
        hasRoute(Route.MaintenanceDetails::class) -> Route.MaintenanceDetails.TITLE
        hasRoute(Route.GpsTrip::class) -> Route.GpsTrip.TITLE
        hasRoute(Route.GpsTripSummary::class) -> Route.GpsTripSummary.TITLE
        else -> ""
    }