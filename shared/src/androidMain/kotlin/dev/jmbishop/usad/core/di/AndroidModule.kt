package dev.jmbishop.usad.core.di

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.room.Room
import androidx.sqlite.driver.bundled.BundledSQLiteDriver
import dev.jmbishop.usad.core.appinfo.AndroidAppInfoProvider
import dev.jmbishop.usad.core.appinfo.AppInfoProvider
import dev.jmbishop.usad.core.data.db.DatabaseInitializer
import dev.jmbishop.usad.core.data.db.UsadDatabase
import dev.jmbishop.usad.core.datastore.createDataStore
import dev.jmbishop.usad.features.location.androidLocationModule
import dev.jmbishop.usad.features.notification.data.permission.AndroidNotificationPermissionChecker
import dev.jmbishop.usad.features.notification.di.androidNotificationModule
import dev.jmbishop.usad.features.notification.domain.permission.NotificationPermissionChecker
import org.koin.dsl.module

fun androidModule(context: Context) = module {
    single<UsadDatabase> {
        Room.databaseBuilder<UsadDatabase>(
            context = context.applicationContext,
            name = context.applicationContext
                .getDatabasePath("usad.db")
                .absolutePath
        )
            .setDriver(BundledSQLiteDriver())
            .build()
    }

    single {
        DatabaseInitializer(
            database = get()
        )
    }

    single<DataStore<Preferences>> {
        createDataStore(context.applicationContext)
    }

    single<AppInfoProvider> {
        AndroidAppInfoProvider(context.applicationContext)
    }

    single<NotificationPermissionChecker> {
        AndroidNotificationPermissionChecker(context.applicationContext)
    }

    includes(androidNotificationModule(context))

    includes(androidLocationModule(context))
}