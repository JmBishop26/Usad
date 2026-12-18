package dev.jmbishop.usad.features.notification.ui.components

import android.Manifest
import android.content.Context
import android.content.Intent
import android.net.Uri
import android.os.Build
import android.provider.Settings
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.platform.LocalContext
import androidx.core.app.NotificationManagerCompat
import dev.jmbishop.usad.features.notification.data.permission.hasNotificationPermission

@Composable
actual fun NotificationPermissionRequester(
    requestToken: Int,
    onPermissionResult: (Boolean) -> Unit
) {
    val context = LocalContext.current

    val permissionLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestPermission()
    ) { isGranted ->
        val isAllowed = isGranted && isNotificationAllowed(context)
        if (isAllowed) {
            onPermissionResult(true)
        } else {
            if (isGranted) {
                openAppNotificationSettings(context)
            }
            onPermissionResult(false)
        }
    }

    LaunchedEffect(requestToken) {
        if (requestToken <= 0) return@LaunchedEffect

        if (isNotificationAllowed(context)) {
            onPermissionResult(true)
            return@LaunchedEffect
        }

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU &&
            !context.hasNotificationPermission()
        ) {
            permissionLauncher.launch(Manifest.permission.POST_NOTIFICATIONS)
        } else {
            openAppNotificationSettings(context)
            onPermissionResult(false)
        }
    }
}

private fun isNotificationAllowed(context: Context): Boolean {
    return context.hasNotificationPermission() &&
            NotificationManagerCompat.from(context).areNotificationsEnabled()
}

private fun openAppNotificationSettings(context: Context) {
    val intent = Intent(Settings.ACTION_APP_NOTIFICATION_SETTINGS).apply {
        putExtra(Settings.EXTRA_APP_PACKAGE, context.packageName)
        addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
    }

    runCatching {
        context.startActivity(intent)
    }.onFailure {
        val fallbackIntent = Intent(Settings.ACTION_APPLICATION_DETAILS_SETTINGS).apply {
            data = Uri.fromParts("package", context.packageName, null)
            addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
        }

        context.startActivity(fallbackIntent)
    }
}
