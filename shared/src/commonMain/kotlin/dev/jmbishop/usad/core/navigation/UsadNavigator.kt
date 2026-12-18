package dev.jmbishop.usad.core.navigation

import androidx.navigation.NavController

class UsadNavigator(
    private val navController: NavController
) {
    fun navigateTo(route: Route) {
        when (route) {
            Route.Back -> navController.popBackStack()
            else -> navController.navigate(route)
        }
    }

    fun navigateAndClearBackStack(
        route: Route,
        popUpToRoute: Route,
        inclusive: Boolean = true
    ) {
        navController.navigate(route) {
            popUpTo(popUpToRoute) {
                this.inclusive = inclusive
            }
            launchSingleTop = true
        }
    }
}