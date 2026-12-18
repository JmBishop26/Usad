package dev.jmbishop.usad.features.notification.domain.repository

import dev.jmbishop.usad.features.notification.domain.model.AppNotificationModel

interface AppNotificationService {

    fun sendNotification(
        notification: AppNotificationModel
    )
}