package dev.jmbishop.usad.features.notification.domain.permission

interface NotificationPermissionChecker {
    fun isNotificationAllowed(): Boolean
}
