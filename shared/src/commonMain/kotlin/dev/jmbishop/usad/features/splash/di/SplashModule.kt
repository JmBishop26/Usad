package dev.jmbishop.usad.features.splash.di


import dev.jmbishop.usad.features.splash.ui.SplashViewModel
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module

val splashModule = module {
    viewModel {
        SplashViewModel(
            databaseInitializer = get(),
            userDataRepository = get(),
            vehicleRepository = get()
        )
    }
}
