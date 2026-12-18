package dev.jmbishop.usad.features.settings.domain.usecase

import dev.jmbishop.usad.core.ui.ThemeMode
import dev.jmbishop.usad.features.settings.data.datastore.ThemeModeDataStore
import kotlinx.coroutines.flow.Flow

class ObserveThemeModeUseCase(
    private val themeModeDataStore: ThemeModeDataStore
) {
    operator fun invoke(): Flow<ThemeMode> {
        return themeModeDataStore.themeMode
    }
}
