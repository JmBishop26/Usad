package dev.jmbishop.usad.core.navigation

import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.toRoute
import dev.jmbishop.usad.core.ui.state.DashboardTopBarState
import dev.jmbishop.usad.features.dashboard.ui.DashboardScreen
import dev.jmbishop.usad.features.maintenance.ui.screen.AddMaintenanceScreen
import dev.jmbishop.usad.features.maintenance.ui.screen.MaintenanceDetailsScreen
import dev.jmbishop.usad.features.maintenance.ui.screen.MaintenanceScreen
import dev.jmbishop.usad.features.notification.domain.model.MaintenanceNavigationTarget
import dev.jmbishop.usad.features.settings.ui.SettingsScreen
import dev.jmbishop.usad.features.settings.ui.item_screen.AboutAppScreen
import dev.jmbishop.usad.features.splash.ui.SplashScreen
import dev.jmbishop.usad.features.trip.display.ui.TripScreen
import dev.jmbishop.usad.features.trip.gps.ui.GpsTripScreen
import dev.jmbishop.usad.features.trip.manual.ui.AddTripScreen
import dev.jmbishop.usad.features.trip.summary.ui.GpsTripSummaryScreen
import dev.jmbishop.usad.features.vehicle.adjust_odometer.ui.AdjustOdometerScreen
import dev.jmbishop.usad.features.vehicle.create.ui.AddVehicleScreen
import dev.jmbishop.usad.features.vehicle.display.ui.VehicleScreen
import dev.jmbishop.usad.features.welcome.ui.WelcomeScreen

@Composable
fun UsadNavHost(
    navHostController: NavHostController,
    navigator: UsadNavigator,
    modifier: Modifier,
    initialMaintenanceNavigationTarget: MaintenanceNavigationTarget?,
    onInitialMaintenanceNavigationConsumed: () -> Unit,
    onDashboardTopBarState: (DashboardTopBarState) -> Unit,
    onBottomBarVisibilityChange: (Boolean) -> Unit,
    onTopBarVisibilityChange: (Boolean) -> Unit,
    onFABVisibilityChange: (Boolean) -> Unit,
    onStartTripClick: (Boolean) -> Unit,
    gpsTripBackRequestToken: Int,
    snackbarHostState: SnackbarHostState,
) {
    NavHost(
        navController = navHostController,
        startDestination = Route.Splash
    ){

        composable<Route.Splash> {
            SplashScreen(
                onNavigateWelcome = {
                    initialMaintenanceNavigationTarget?.let {
                        onInitialMaintenanceNavigationConsumed()
                        navigator.navigateTo(
                            Route.Dashboard
                        )
                    } ?: navigator.navigateTo(Route.Welcome)
                },
                onNavigateDashboard = {
                    initialMaintenanceNavigationTarget?.let {
                        onInitialMaintenanceNavigationConsumed()
                        navigator.navigateTo(
                            Route.Dashboard
                        )
                    } ?: navigator.navigateTo(Route.Dashboard)
                },
            )
        }
        composable<Route.Welcome> {
            WelcomeScreen(onGetStartedClick = { navigator.navigateTo(Route.AddVehicle) })
        }

        composable<Route.Dashboard> {
            DashboardScreen(
                modifier = modifier,
                onDashboardTopBarState = onDashboardTopBarState,
                onBottomBarVisibilityChange = onBottomBarVisibilityChange,
                onTopBarVisibilityChange = onTopBarVisibilityChange,
                onFABVisibilityChange = onFABVisibilityChange,
                navigateToAddVehicle = { navigator.navigateTo(Route.AddVehicle) },
                onAddTripClick = { navigator.navigateTo(Route.AddTrip(it)) },
                onStartTripClick = onStartTripClick,
                onAdjustOdometerClick = { navigator.navigateTo(Route.AdjustOdometer(it)) },
                onSeeAllTripClick = { navigator.navigateTo(Route.Trip(it)) },
                onSeeAllMaintenanceClick = { navigator.navigateTo(Route.Maintenance(it)) },
            )
        }

        composable<Route.AddVehicle> {
            AddVehicleScreen(
                modifier = modifier,
                onSuccessSaveNavigation = { navigator.navigateTo(Route.Dashboard) },
                onBottomBarVisibilityChange = onBottomBarVisibilityChange,
                onTopBarVisibilityChange = onTopBarVisibilityChange,
                onBackClick = { navigator.navigateTo(Route.Back) }
            )
        }

        composable<Route.AddTrip> {
            val route = it.toRoute<Route.AddTrip>()

            AddTripScreen(
                vehicleId = route.vehicleId,
                modifier = modifier,
                navigateToDashboard = {
                    navigator.navigateAndClearBackStack(
                        route = Route.Dashboard,
                        popUpToRoute = Route.AddTrip(route.vehicleId)
                    )
                },
                onBottomBarVisibilityChange = onBottomBarVisibilityChange,
                onTopBarVisibilityChange = onTopBarVisibilityChange,
            )
        }

        composable<Route.Maintenance> {
            val route = it.toRoute<Route.Maintenance>()
            MaintenanceScreen(
                modifier = modifier,
                onAddMaintenanceClick = { navigator.navigateTo(Route.AddMaintenance(route.vehicleId)) },
                onMaintenanceDetailsClick = { maintenanceId ->
                    navigator.navigateTo(
                        Route.MaintenanceDetails(
                            vehicleId = route.vehicleId,
                            maintenanceId = maintenanceId
                        )
                    )
                }
            )
        }


        composable<Route.AddMaintenance> {
            val route = it.toRoute<Route.AddMaintenance>()

            AddMaintenanceScreen(
                modifier = modifier,
                vehicleId = route.vehicleId,
                onSuccessClick = {
                    navigator.navigateAndClearBackStack(
                        route = Route.Dashboard,
                        popUpToRoute = Route.AddMaintenance(route.vehicleId)
                    )
                },
                onBottomBarVisibilityChange = onBottomBarVisibilityChange,
                onTopBarVisibilityChange = onTopBarVisibilityChange,
            )
        }

        composable<Route.Trip> {
            TripScreen(
                modifier = modifier,
                onStartTripClick = onStartTripClick
            )
        }

        composable<Route.Vehicle> {
            VehicleScreen(
                modifier = modifier,
                onAddVehicleClick = { navigator.navigateTo(Route.AddVehicle) }
            )
        }

        composable<Route.Settings> {
            SettingsScreen(
                modifier = modifier,
                snackbarHostState = snackbarHostState,
                onAboutAppClick = { navigator.navigateTo(Route.AboutAppScreen) }
            )
        }

        composable<Route.AboutAppScreen> {
            AboutAppScreen(modifier = modifier)
        }

        composable<Route.AdjustOdometer> {
            val route = it.toRoute<Route.AdjustOdometer>()
            AdjustOdometerScreen(
                modifier = modifier,
                vehicleId = route.vehicleId,
                onSuccessClick = {
                    navigator.navigateAndClearBackStack(
                        route = Route.Dashboard,
                        popUpToRoute = Route.AdjustOdometer(route.vehicleId)
                    )
                },
                onBottomBarVisibilityChange = onBottomBarVisibilityChange,
                onTopBarVisibilityChange = onTopBarVisibilityChange,
            )
        }

        composable<Route.MaintenanceDetails> {
            val route = it.toRoute<Route.MaintenanceDetails>()
            MaintenanceDetailsScreen(
                modifier = modifier,
                vehicleId = route.vehicleId,
                maintenanceId = route.maintenanceId,
                onBottomBarVisibilityChange = onBottomBarVisibilityChange,
                onTopBarVisibilityChange = onTopBarVisibilityChange,
                onMaintenanceDeleted = {
                    navigator.navigateTo(Route.Back)
                }
            )
        }

        composable<Route.GpsTrip> {
            val route = it.toRoute<Route.GpsTrip>()
            GpsTripScreen(
                modifier = modifier,
                backRequestToken = gpsTripBackRequestToken,
                onBackConfirmed = { navigator.navigateTo(Route.Back) },
                onTripEndConfirmed = { summaryData ->
                    navigator.navigateTo(
                        Route.GpsTripSummary(
                            vehicleId = route.vehicleId,
                            distanceInMeters = summaryData.distanceInMeters,
                            durationMillis = summaryData.durationMillis,
                            averageSpeedMps = summaryData.averageSpeedMps,
                            startedAtEpochMillis = summaryData.startedAtEpochMillis,
                            endedAtEpochMillis = summaryData.endedAtEpochMillis,
                            preferredDistanceUnitName = summaryData.preferredDistanceUnitName
                        )
                    )
                }
            )
        }

        composable<Route.GpsTripSummary> {
            val route = it.toRoute<Route.GpsTripSummary>()
            GpsTripSummaryScreen(
                modifier = modifier,
                vehicleId = route.vehicleId,
                distanceInMeters = route.distanceInMeters,
                durationMillis = route.durationMillis,
                averageSpeedMps = route.averageSpeedMps,
                startedAtEpochMillis = route.startedAtEpochMillis,
                endedAtEpochMillis = route.endedAtEpochMillis,
                preferredDistanceUnitName = route.preferredDistanceUnitName,
                onBottomBarVisibilityChange = onBottomBarVisibilityChange,
                onTopBarVisibilityChange = onTopBarVisibilityChange,
                onTripSaved = {
                    navigator.navigateAndClearBackStack(
                        route = Route.Trip(route.vehicleId),
                        popUpToRoute = Route.GpsTrip(route.vehicleId)
                    )
                }
            )
        }
    }
}