package dev.jmbishop.usad.core.di

import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import dev.jmbishop.usad.core.appinfo.AppInfoProvider
import dev.jmbishop.usad.core.appinfo.IosAppInfoProvider
import dev.jmbishop.usad.core.datastore.createDataStore
import dev.jmbishop.usad.features.notification.data.permission.IosNotificationPermissionChecker
import dev.jmbishop.usad.features.notification.domain.permission.NotificationPermissionChecker
import org.koin.dsl.module

val iosPlatformModule = module {
    single<DataStore<Preferences>> {
        createDataStore()
    }

    single<AppInfoProvider> {
        IosAppInfoProvider()
    }

    single<NotificationPermissionChecker> {
        IosNotificationPermissionChecker()
    }
}