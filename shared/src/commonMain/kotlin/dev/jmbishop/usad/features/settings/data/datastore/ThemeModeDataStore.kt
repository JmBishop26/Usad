package dev.jmbishop.usad.features.settings.data.datastore

import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import dev.jmbishop.usad.core.ui.ThemeMode
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class ThemeModeDataStore(
    private val dataStore: DataStore<Preferences>
) {
    val themeMode: Flow<ThemeMode> = dataStore.data.map { preferences ->
        val savedThemeMode = preferences[ThemePreferenceKeys.THEME_MODE]
        ThemeMode.entries.find { mode ->
            mode.name == savedThemeMode
        } ?: ThemeMode.SYSTEM
    }

    suspend fun setThemeMode(themeMode: ThemeMode) {
        dataStore.edit { preferences ->
            preferences[ThemePreferenceKeys.THEME_MODE] = themeMode.name
        }
    }
}
