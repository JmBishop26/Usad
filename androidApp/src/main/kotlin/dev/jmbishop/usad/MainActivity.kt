package dev.jmbishop.usad

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import androidx.lifecycle.lifecycleScope
import dev.jmbishop.usad.core.domain.repository.UserDataRepository
import dev.jmbishop.usad.core.permission.AppPermissionHandler
import dev.jmbishop.usad.features.notification.domain.model.MaintenanceNavigationTarget
import dev.jmbishop.usad.features.notification.domain.model.NotificationIntentKeys
import kotlinx.coroutines.launch
import org.koin.core.context.GlobalContext

class MainActivity : ComponentActivity() {
    private var maintenanceNavigationTarget: MaintenanceNavigationTarget? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        installSplashScreen()
        super.onCreate(savedInstanceState)
        maintenanceNavigationTarget = intent.toMaintenanceNavigationTarget()
        updateActiveVehicleFromNotificationTarget()

        setContent {
            AppPermissionHandler()
            UsadApp(
                initialMaintenanceNavigationTarget = maintenanceNavigationTarget,
                onInitialMaintenanceNavigationConsumed = {
                    maintenanceNavigationTarget = null
                }
            )
        }
    }

    override fun onNewIntent(intent: Intent) {
        super.onNewIntent(intent)
        setIntent(intent)
        recreate()
    }

    private fun Intent?.toMaintenanceNavigationTarget(): MaintenanceNavigationTarget? {
        val source = this ?: return null

        val vehicleId = source.getLongExtra(
            NotificationIntentKeys.EXTRA_VEHICLE_ID,
            -1L
        )
        val maintenanceId = source.getLongExtra(
            NotificationIntentKeys.EXTRA_MAINTENANCE_ID,
            0L
        )

        if (vehicleId <= 0L) {
            return null
        }

        return MaintenanceNavigationTarget(
            vehicleId = vehicleId,
            maintenanceId = maintenanceId
        )
    }

    private fun updateActiveVehicleFromNotificationTarget() {
        val target = maintenanceNavigationTarget ?: return

        lifecycleScope.launch {
            runCatching {
                GlobalContext.get()
                    .get<UserDataRepository>()
                    .updateActiveVehicleId(target.vehicleId)
            }
        }
    }
}

@Preview
@Composable
fun UsadAppAndroidPreview() {
    UsadApp()
}