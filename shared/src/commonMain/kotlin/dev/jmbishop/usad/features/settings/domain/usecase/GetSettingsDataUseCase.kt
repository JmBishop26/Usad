package dev.jmbishop.usad.features.settings.domain.usecase

import dev.jmbishop.usad.core.domain.usecase.ObserveUserVehiclesUseCase
import dev.jmbishop.usad.features.notification.data.datastore.NotificationPreferencesDataStore
import dev.jmbishop.usad.features.settings.data.datastore.ThemeModeDataStore
import dev.jmbishop.usad.features.settings.domain.model.SettingsUIDataModel
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.combine

class GetSettingsDataUseCase(
    private val loadUserVehiclesUseCase: ObserveUserVehiclesUseCase,
    private val notificationPreferencesDataStore: NotificationPreferencesDataStore,
    private val themeModeDataStore: ThemeModeDataStore
) {
    operator fun invoke(): Flow<SettingsUIDataModel> {
        return combine(
            loadUserVehiclesUseCase.invoke(),
            notificationPreferencesDataStore.preferences,
            themeModeDataStore.themeMode
        ) { userVehicleData, notificationPreferences, themeMode ->
            SettingsUIDataModel(
                preferredDistanceUnit = userVehicleData.userData.preferredDistanceUnit,
                globalMaintenanceNotificationEnabled = notificationPreferences.globalMaintenanceNotificationEnabled,
                themeMode = themeMode
            )
        }
    }
}