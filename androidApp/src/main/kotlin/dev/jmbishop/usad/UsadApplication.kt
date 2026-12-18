package dev.jmbishop.usad

import android.app.Application
import dev.jmbishop.usad.core.di.androidModule
import dev.jmbishop.usad.core.di.initKoin
import dev.jmbishop.usad.features.notification.data.scheduler.MaintenanceReminderScheduler

class UsadApplication : Application() {

    override fun onCreate() {
        super.onCreate()

        initKoin(
            platformModule = androidModule(this)
        )

        MaintenanceReminderScheduler.scheduleDaily8Am(this)
    }
}