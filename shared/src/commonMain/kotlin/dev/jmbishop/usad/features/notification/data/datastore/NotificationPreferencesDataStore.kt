package dev.jmbishop.usad.features.notification.data.datastore

import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import dev.jmbishop.usad.features.notification.domain.model.NotificationPreferences
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class NotificationPreferencesDataStore(
    private val dataStore: DataStore<Preferences>
) {

    val preferences: Flow<NotificationPreferences> =
        dataStore.data.map { preferences ->
            NotificationPreferences(
                globalMaintenanceNotificationEnabled = preferences[
                    NotificationPreferenceKeys
                        .GLOBAL_MAINTENANCE_NOTIFICATION_ENABLED
                ] ?: true
            )
        }

    suspend fun setGlobalMaintenanceNotificationEnabled(
        enabled: Boolean
    ) {
        dataStore.edit { preferences ->
            preferences[
                NotificationPreferenceKeys
                    .GLOBAL_MAINTENANCE_NOTIFICATION_ENABLED
            ] = enabled
        }
    }
}