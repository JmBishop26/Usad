package dev.jmbishop.usad.features.notification.data.permission

import android.content.Context
import androidx.core.app.NotificationManagerCompat
import dev.jmbishop.usad.features.notification.domain.permission.NotificationPermissionChecker

class AndroidNotificationPermissionChecker(
    private val context: Context
) : NotificationPermissionChecker {
    override fun isNotificationAllowed(): Boolean {
        return context.hasNotificationPermission() &&
                NotificationManagerCompat.from(context).areNotificationsEnabled()
    }
}
