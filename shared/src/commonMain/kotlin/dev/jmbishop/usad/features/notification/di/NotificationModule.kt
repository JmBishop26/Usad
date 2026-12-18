package dev.jmbishop.usad.features.notification.di

import dev.jmbishop.usad.features.notification.data.datastore.MaintenanceNotificationStateDataStore
import dev.jmbishop.usad.features.notification.data.datastore.NotificationPreferencesDataStore
import dev.jmbishop.usad.features.notification.domain.usecase.UpdateMaintenanceNotificationUseCase
import dev.jmbishop.usad.features.notification.ui.viewmodel.NotificationViewModel
import org.koin.dsl.module

val notificationModule = module {
    single {
        NotificationPreferencesDataStore(
            dataStore = get()
        )
    }

    single {
        MaintenanceNotificationStateDataStore(
            dataStore = get()
        )
    }

    factory {
        UpdateMaintenanceNotificationUseCase(
            notificationPreferencesDataStore = get()
        )
    }

    single {
        NotificationViewModel()
    }
}