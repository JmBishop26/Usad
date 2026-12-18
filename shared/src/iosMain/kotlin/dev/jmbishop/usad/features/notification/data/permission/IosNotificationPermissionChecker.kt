package dev.jmbishop.usad.features.notification.data.permission

import dev.jmbishop.usad.features.notification.domain.permission.NotificationPermissionChecker

class IosNotificationPermissionChecker : NotificationPermissionChecker {
    override fun isNotificationAllowed(): Boolean = true
}
