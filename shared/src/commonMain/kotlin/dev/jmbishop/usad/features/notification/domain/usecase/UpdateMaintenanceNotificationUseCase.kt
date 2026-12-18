package dev.jmbishop.usad.features.notification.domain.usecase

import dev.jmbishop.usad.features.notification.data.datastore.NotificationPreferencesDataStore

class UpdateMaintenanceNotificationUseCase(
    private val notificationPreferencesDataStore: NotificationPreferencesDataStore
) {
    suspend operator fun invoke(enabled: Boolean) {
        notificationPreferencesDataStore.setGlobalMaintenanceNotificationEnabled(enabled)
    }
}