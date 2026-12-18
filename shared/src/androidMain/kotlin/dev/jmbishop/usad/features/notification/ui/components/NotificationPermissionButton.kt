package dev.jmbishop.usad.features.notification.ui.components

import android.Manifest
import android.content.Intent
import android.os.Build
import android.provider.Settings
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext
import androidx.core.app.NotificationManagerCompat
import dev.jmbishop.usad.core.ui.components.UsadButton
import dev.jmbishop.usad.features.notification.data.permission.hasNotificationPermission

@Composable
actual fun NotificationPermissionButton(
    onPermissionGranted: () -> Unit
) {
    val context = LocalContext.current

    val permissionLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestPermission()
    ) { isGranted ->
        if (isGranted && NotificationManagerCompat.from(context).areNotificationsEnabled()) {
            onPermissionGranted()
        } else if (isGranted) {
            openAppNotificationSettings(context)
        }
    }

    UsadButton(
        onClick = {
            val areNotificationsEnabled =
                NotificationManagerCompat.from(context).areNotificationsEnabled()

            if (context.hasNotificationPermission() && areNotificationsEnabled) {
                onPermissionGranted()
                return@UsadButton
            }

            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU &&
                !context.hasNotificationPermission()
            ) {
                permissionLauncher.launch(
                    Manifest.permission.POST_NOTIFICATIONS
                )
            } else {
                openAppNotificationSettings(context)
            }
        },
        text = "Enable Notifications"
    )
}

private fun openAppNotificationSettings(context: android.content.Context) {
    val intent = Intent(Settings.ACTION_APP_NOTIFICATION_SETTINGS).apply {
        putExtra(Settings.EXTRA_APP_PACKAGE, context.packageName)
        addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
    }

    runCatching {
        context.startActivity(intent)
    }.onFailure {
        val fallbackIntent = Intent(Settings.ACTION_APPLICATION_DETAILS_SETTINGS).apply {
            data = android.net.Uri.fromParts("package", context.packageName, null)
            addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
        }

        context.startActivity(fallbackIntent)
    }
}