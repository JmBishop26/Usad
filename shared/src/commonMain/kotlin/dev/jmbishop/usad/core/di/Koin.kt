package dev.jmbishop.usad.core.di

import dev.jmbishop.usad.features.dashboard.di.dashboardModule
import dev.jmbishop.usad.features.maintenance.di.maintenanceModule
import dev.jmbishop.usad.features.notification.di.notificationModule
import dev.jmbishop.usad.features.settings.di.settingsModule
import dev.jmbishop.usad.features.splash.di.splashModule
import dev.jmbishop.usad.features.trip.di.tripModule
import dev.jmbishop.usad.features.user.di.userModule
import dev.jmbishop.usad.features.vehicle.di.vehicleModule
import org.koin.core.context.startKoin
import org.koin.core.module.Module

fun initKoin(
    platformModule: Module
) {
    startKoin {
        modules(
            platformModule,

            coreModule,
            splashModule,
            dashboardModule,
            vehicleModule,
            maintenanceModule,
            tripModule,
            userModule,
            settingsModule,

            notificationModule
        )
    }
}