package dev.jmbishop.usad.features.notification.di

import android.content.Context
import dev.jmbishop.usad.features.notification.data.repository_impl.AndroidNotificationService
import dev.jmbishop.usad.features.notification.domain.repository.AppNotificationService
import org.koin.dsl.module

fun androidNotificationModule(context: Context) = module {
    single<AppNotificationService> {
        AndroidNotificationService(
            context = context.applicationContext
        )
    }
}