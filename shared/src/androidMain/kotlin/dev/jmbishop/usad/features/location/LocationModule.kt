package dev.jmbishop.usad.features.location

import android.content.Context
import dev.jmbishop.usad.features.location.data.repository_impl.AndroidLocationDataSource
import dev.jmbishop.usad.features.trip.domain.repository.LocationDataSource
import org.koin.dsl.module

fun androidLocationModule(context: Context) = module {
    single<LocationDataSource> {
        AndroidLocationDataSource(
            context = context.applicationContext
        )
    }
}
