package dev.jmbishop.usad.features.notification.data.datastore

import androidx.datastore.preferences.core.booleanPreferencesKey

internal object NotificationPreferenceKeys {

    val GLOBAL_MAINTENANCE_NOTIFICATION_ENABLED =
        booleanPreferencesKey("global_maintenance_notification_enabled")
}