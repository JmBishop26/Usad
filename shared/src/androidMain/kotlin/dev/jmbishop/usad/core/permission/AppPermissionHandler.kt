package dev.jmbishop.usad.core.permission

import android.Manifest
import android.content.Context
import android.content.pm.PackageManager
import android.os.Build
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.platform.LocalContext
import androidx.core.content.ContextCompat

@Composable
fun AppPermissionHandler() {
    val context = LocalContext.current

    val notificationLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestPermission()
    ) {
        // Notification permission result
    }

    val locationLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestPermission()
    ) {
        requestNotificationPermission(
            context = context,
            launcher = notificationLauncher
        )
    }

    LaunchedEffect(Unit) {
        val locationRequestStarted = requestLocationPermission(
            context = context,
            launcher = locationLauncher
        )
        if (!locationRequestStarted) {
            requestNotificationPermission(
                context = context,
                launcher = notificationLauncher
            )
        }
    }
}

private fun requestLocationPermission(
    context: Context,
    launcher: androidx.activity.result.ActivityResultLauncher<String>
): Boolean {
    val hasFineLocation =
        ContextCompat.checkSelfPermission(
            context,
            Manifest.permission.ACCESS_FINE_LOCATION
        ) == PackageManager.PERMISSION_GRANTED

    if (!hasFineLocation) {
        launcher.launch(Manifest.permission.ACCESS_FINE_LOCATION)
        return true
    }

    return false
}

private fun requestNotificationPermission(
    context: Context,
    launcher: androidx.activity.result.ActivityResultLauncher<String>
) {
    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
        val hasPermission =
            ContextCompat.checkSelfPermission(
                context,
                Manifest.permission.POST_NOTIFICATIONS
            ) == PackageManager.PERMISSION_GRANTED

        if (!hasPermission) {
            launcher.launch(Manifest.permission.POST_NOTIFICATIONS)
        }
    }
}