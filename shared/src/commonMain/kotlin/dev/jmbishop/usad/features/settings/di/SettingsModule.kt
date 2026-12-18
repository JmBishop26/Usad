package dev.jmbishop.usad.features.settings.di

import dev.jmbishop.usad.features.settings.data.datastore.ThemeModeDataStore
import dev.jmbishop.usad.features.settings.domain.usecase.GetSettingsDataUseCase
import dev.jmbishop.usad.features.settings.domain.usecase.ObserveThemeModeUseCase
import dev.jmbishop.usad.features.settings.domain.usecase.UpdateThemeModeUseCase
import dev.jmbishop.usad.features.settings.ui.SettingsViewModel
import dev.jmbishop.usad.features.settings.ui.item_viewmodel.AboutAppViewModel
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module

val settingsModule = module {
    single {
        ThemeModeDataStore(
            dataStore = get()
        )
    }

    viewModel<SettingsViewModel> {
        SettingsViewModel(
            getSettingsDataUseCase = get(),
            updatePreferredDistanceUnitUseCase = get(),
            updateMaintenanceNotificationUseCase = get(),
            updateThemeModeUseCase = get(),
            notificationPermissionChecker = get()
        )
    }

    factory {
        GetSettingsDataUseCase(
            loadUserVehiclesUseCase = get(),
            notificationPreferencesDataStore = get(),
            themeModeDataStore = get()
        )
    }

    factory {
        UpdateThemeModeUseCase(
            themeModeDataStore = get()
        )
    }

    factory {
        ObserveThemeModeUseCase(
            themeModeDataStore = get()
        )
    }

    viewModel<AboutAppViewModel> {
        AboutAppViewModel(
            appInfoProvider = get()
        )
    }
}