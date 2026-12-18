package dev.jmbishop.usad.features.dashboard.di


import dev.jmbishop.usad.features.dashboard.domain.usecase.LoadDashboardUseCase
import dev.jmbishop.usad.features.dashboard.ui.DashboardViewModel
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module

val dashboardModule = module {
    viewModel {
        DashboardViewModel(
            loadDashboardUseCase = get(),
            userDataRepository = get()
        )
    }

    factory {
        LoadDashboardUseCase(
            observeUserVehiclesUseCase = get(),
            vehicleRepository = get(),
        )
    }
}