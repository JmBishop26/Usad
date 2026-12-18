package dev.jmbishop.usad.features.notification.data.datastore

import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import kotlinx.coroutines.flow.first

class MaintenanceNotificationStateDataStore(
    private val dataStore: DataStore<Preferences>
) {
    suspend fun wasNotifiedToday(
        vehicleId: Long,
        maintenanceId: Long,
        dateKey: String
    ): Boolean {
        val key = notificationDateKey(vehicleId, maintenanceId)
        val preferences = dataStore.data
        return preferences.first()[key] == dateKey
    }

    suspend fun markAsNotifiedToday(
        vehicleId: Long,
        maintenanceId: Long,
        dateKey: String
    ) {
        val key = notificationDateKey(vehicleId, maintenanceId)
        dataStore.edit { preferences ->
            preferences[key] = dateKey
        }
    }

    private fun notificationDateKey(
        vehicleId: Long,
        maintenanceId: Long
    ) = stringPreferencesKey("maintenance_last_notified_${vehicleId}_$maintenanceId")
}
