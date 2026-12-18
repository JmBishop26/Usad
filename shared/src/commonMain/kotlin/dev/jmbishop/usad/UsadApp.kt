package dev.jmbishop.usad

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.compose.rememberNavController
import dev.jmbishop.usad.core.domain.repository.UserDataRepository
import dev.jmbishop.usad.core.navigation.Route
import dev.jmbishop.usad.core.navigation.UsadNavHost
import dev.jmbishop.usad.core.navigation.UsadNavigator
import dev.jmbishop.usad.core.ui.ThemeMode
import dev.jmbishop.usad.core.ui.UsadTheme
import dev.jmbishop.usad.core.ui.components.UsadNotificationHost
import dev.jmbishop.usad.core.ui.components.UsadScaffold
import dev.jmbishop.usad.core.ui.state.DashboardTopBarState
import dev.jmbishop.usad.features.notification.domain.model.MaintenanceNavigationTarget
import dev.jmbishop.usad.features.notification.ui.viewmodel.NotificationViewModel
import dev.jmbishop.usad.features.settings.domain.usecase.ObserveThemeModeUseCase
import kotlinx.coroutines.launch
import org.koin.compose.koinInject
import org.koin.compose.viewmodel.koinViewModel


@Composable
fun UsadApp(
    initialMaintenanceNavigationTarget: MaintenanceNavigationTarget? = null,
    onInitialMaintenanceNavigationConsumed: () -> Unit = {},
) {

    val notificationViewModel: NotificationViewModel = koinViewModel()
    val userDataRepository: UserDataRepository = koinInject()
    val observeThemeModeUseCase: ObserveThemeModeUseCase = koinInject()
    val navController = rememberNavController()
    val coroutineScope = rememberCoroutineScope()
    val systemInDarkTheme = isSystemInDarkTheme()

    val navigator = remember(navController) {
        UsadNavigator(navController)
    }

    val snackbarHostState = remember {
        SnackbarHostState()
    }

    val notifications by notificationViewModel.notifications.collectAsStateWithLifecycle()
    val themeMode by observeThemeModeUseCase()
        .collectAsStateWithLifecycle(initialValue = ThemeMode.SYSTEM)

    var showBottomBar by remember {
        mutableStateOf(true)
    }

    var showTopBar by remember {
        mutableStateOf(true)
    }

    var dashboardTopBarState by remember {
        mutableStateOf(DashboardTopBarState())
    }

    var showStartTripBottomSheet by rememberSaveable {
        mutableStateOf(false)
    }

    var showFAB by remember {
        mutableStateOf(true)
    }
    var gpsTripBackRequestToken by remember {
        mutableStateOf(0)
    }

    val darkTheme = when (themeMode) {
        ThemeMode.SYSTEM -> systemInDarkTheme
        ThemeMode.LIGHT -> false
        ThemeMode.DARK -> true
    }

    UsadTheme(
        darkTheme = darkTheme
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding()
                .navigationBarsPadding()
        ) {
            // Main application
            UsadScaffold(
                navController = navController,
                navigator = navigator,
                dashboardTopBarState = dashboardTopBarState,
                showBottomBar = showBottomBar,
                showTopBar = showTopBar,
                showStartTripBottomSheet = showStartTripBottomSheet,
                showFAB = showFAB,
                onGpsTripBackRequested = {
                    gpsTripBackRequestToken += 1
                },
                onStartTripClick = {
                    showStartTripBottomSheet = it
                },
                snackbarHostState = snackbarHostState,
            ) { innerPadding ->

            UsadNavHost(
                    navHostController = navController,
                    navigator = navigator,
                    modifier = Modifier.padding(innerPadding),
                initialMaintenanceNavigationTarget = initialMaintenanceNavigationTarget,
                onInitialMaintenanceNavigationConsumed = onInitialMaintenanceNavigationConsumed,
                    onDashboardTopBarState = {
                        dashboardTopBarState = it
                    },
                    onBottomBarVisibilityChange = {
                        showBottomBar = it
                    },
                    onTopBarVisibilityChange = {
                        showTopBar = it
                    },
                    onFABVisibilityChange = {
                        showFAB = it
                    },
                    onStartTripClick = {
                        showStartTripBottomSheet = it
                    },
                gpsTripBackRequestToken = gpsTripBackRequestToken,
                    snackbarHostState = snackbarHostState,
                )
            }

            UsadNotificationHost(
                modifier = Modifier.align(Alignment.TopCenter),
                notifications = notifications,
                onDismiss = notificationViewModel::dismissNotification,
                onNotificationClick = { _, vehicleId, id ->
                    notificationViewModel.dismissNotification(id)
                    coroutineScope.launch {
                        runCatching {
                            userDataRepository.updateActiveVehicleId(vehicleId)
                        }
                        navController.navigate(Route.Dashboard) {
                            launchSingleTop = true
                        }
                    }
                }
            )
        }
    }
}
