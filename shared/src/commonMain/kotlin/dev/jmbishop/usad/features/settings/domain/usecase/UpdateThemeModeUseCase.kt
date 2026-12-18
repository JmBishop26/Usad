package dev.jmbishop.usad.features.settings.domain.usecase

import dev.jmbishop.usad.core.ui.ThemeMode
import dev.jmbishop.usad.features.settings.data.datastore.ThemeModeDataStore

class UpdateThemeModeUseCase(
    private val themeModeDataStore: ThemeModeDataStore
) {
    suspend operator fun invoke(themeMode: ThemeMode) {
        themeModeDataStore.setThemeMode(themeMode)
    }
}
