package dev.jmbishop.usad.core.ui.components

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Build
import androidx.compose.material.icons.filled.Dashboard
import androidx.compose.material.icons.filled.DirectionsCar
import androidx.compose.material.icons.filled.Route
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.navigation.NavController
import androidx.navigation.NavDestination
import androidx.navigation.NavDestination.Companion.hasRoute
import dev.jmbishop.usad.core.navigation.Route


@Composable
fun UsadBottomNavigation(
    navController: NavController,
    currentDestination: NavDestination,
    selectedVehicleId: Long?
) {
    NavigationBar(
        containerColor = MaterialTheme.colorScheme.secondaryContainer
    ) {
        bottomNavItems.forEach { item ->
            val selected = when (item.tab) {
                BottomNavTab.DASHBOARD -> currentDestination.hasRoute<Route.Dashboard>()

                BottomNavTab.TRIP -> currentDestination.hasRoute<Route.Trip>()

                BottomNavTab.MAINTENANCE -> currentDestination.hasRoute<Route.Maintenance>()

                BottomNavTab.VEHICLE -> currentDestination.hasRoute<Route.Vehicle>()

                BottomNavTab.SETTINGS -> currentDestination.hasRoute<Route.Settings>()
            }

            NavigationBarItem(
                selected = selected,
                onClick = {
                    if (!selected) {
                        if (item.tab == BottomNavTab.DASHBOARD) {
                            val popped = navController.popBackStack<Route.Dashboard>(
                                inclusive = false
                            )
                            if (!popped) {
                                navController.navigate(Route.Dashboard) {
                                    launchSingleTop = true
                                }
                            }
                        } else {
                            val route = item.route(selectedVehicleId)

                            navController.navigate(route) {
                                launchSingleTop = true

                                popUpTo<Route.Dashboard> {
                                    inclusive = false
                                }
                            }
                        }
                    }
                },
                icon = {
                    item.icon()
                },
                label = {
                    Text(
                        text = item.label,
                        maxLines = 1,
                        style = MaterialTheme.typography.labelSmall.copy(
                            color = Color.Unspecified,
                            fontWeight = FontWeight.Bold
                        )
                    )
                },
                colors = NavigationBarItemDefaults.colors(
                    indicatorColor = MaterialTheme.colorScheme.primaryContainer,
                    unselectedTextColor = MaterialTheme.colorScheme.onSurfaceVariant,
                    selectedTextColor = MaterialTheme.colorScheme.onSurface
                ),
            )
        }
    }
}
val bottomNavItems = listOf(
    BottomNavItem(
        tab = BottomNavTab.DASHBOARD,
        route = { Route.Dashboard },
        icon = { Icon(
            imageVector = Icons.Default.Dashboard,
            contentDescription = "Dashboard Icon"
        ) },
        label = "Dashboard"
    ),
    BottomNavItem(
        tab = BottomNavTab.TRIP,
        route = { vehicleId ->
            requireNotNull(vehicleId) {
                "Selected vehicle ID is required"
            }.let { Route.Trip(vehicleId = it) }
        },
        icon = { Icon(
            imageVector = Icons.Default.Route,
            contentDescription = "Trip Icon"
        ) },
        label = "Trip"
    ),
    BottomNavItem(
        tab = BottomNavTab.MAINTENANCE,
        route = { vehicleId ->
            requireNotNull(vehicleId) {
                "Selected vehicle ID is required"
            }.let { Route.Maintenance(vehicleId = it) }
        },
        icon = { Icon(
            imageVector = Icons.Default.Build,
            contentDescription = "Maintenance Icon"
        ) },
        label = "Maintenance"
    ),
    BottomNavItem(
        tab = BottomNavTab.VEHICLE,
        route = { Route.Vehicle },
        icon = { Icon(
            imageVector = Icons.Default.DirectionsCar,
            contentDescription = "Vehicle Icon"
        ) },
        label = "Vehicle"
    ),
    BottomNavItem(
        tab = BottomNavTab.SETTINGS,
        route = { Route.Settings },
        icon = { Icon(
            imageVector = Icons.Default.Settings,
            contentDescription = "Settings Icon"
        ) },
        label = "Settings"
    )
)


enum class BottomNavTab {
    DASHBOARD,
    TRIP,
    MAINTENANCE,
    VEHICLE,
    SETTINGS,
}

data class BottomNavItem(
    val tab: BottomNavTab,
    val route: (Long?) -> Route,
    val icon: @Composable () -> Unit,
    val label: String
)