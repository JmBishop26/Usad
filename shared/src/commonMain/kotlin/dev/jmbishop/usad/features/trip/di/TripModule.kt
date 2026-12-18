package dev.jmbishop.usad.features.trip.di

import dev.jmbishop.usad.core.data.db.UsadDatabase
import dev.jmbishop.usad.features.trip.data.local.dao.TripDao
import dev.jmbishop.usad.features.trip.data.local.transaction.TripTransaction
import dev.jmbishop.usad.features.trip.data.repository_impl.TripRepositoryImpl
import dev.jmbishop.usad.features.trip.display.ui.TripViewModel
import dev.jmbishop.usad.features.trip.domain.repository.TripRepository
import dev.jmbishop.usad.features.trip.domain.usecase.AddGpsTripUseCase
import dev.jmbishop.usad.features.trip.domain.usecase.AddManualTripUseCase
import dev.jmbishop.usad.features.trip.domain.usecase.BuildMaintenanceTripNotificationsUseCase
import dev.jmbishop.usad.features.trip.domain.usecase.LoadTripsUseCase
import dev.jmbishop.usad.features.trip.gps.ui.GpsTripViewModel
import dev.jmbishop.usad.features.trip.manual.ui.AddTripViewModel
import dev.jmbishop.usad.features.trip.summary.ui.GpsTripSummaryViewModel
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module

val tripModule = module {

    single<TripDao> {
        get<UsadDatabase>().tripDao()
    }

    viewModel<AddTripViewModel> {
        AddTripViewModel(
            userDataRepository = get(),
            addManualTripUseCase = get(),
            notificationViewModel = get()
        )
    }

    viewModel<TripViewModel> {
        TripViewModel(
            loadTripsUseCase = get()
        )
    }

    factory {
        AddManualTripUseCase(
            tripRepository = get(),
            userDataRepository = get(),
            buildMaintenanceTripNotificationsUseCase = get()
        )
    }

    factory {
        AddGpsTripUseCase(
            tripRepository = get(),
            userDataRepository = get(),
            buildMaintenanceTripNotificationsUseCase = get()
        )
    }

    factory {
        BuildMaintenanceTripNotificationsUseCase(
            maintenanceRepository = get(),
            vehicleRepository = get()
        )
    }

    factory {
        LoadTripsUseCase(
            userVehiclesUseCase = get(),
            tripRepository = get()
        )
    }

    single<TripRepository> {
        TripRepositoryImpl(
            tripDao = get(),
            tripTransaction = get()
        )
    }

    single<TripTransaction> {
        TripTransaction(
            vehicleTransaction = get(),
            tripDao = get(),
            database = get()
        )
    }

    viewModel<GpsTripViewModel> {
        GpsTripViewModel(
            locationDataSource = get(),
            userDataRepository = get()
        )
    }

    viewModel<GpsTripSummaryViewModel> {
        GpsTripSummaryViewModel(
            userDataRepository = get(),
            vehicleRepository = get(),
            addGpsTripUseCase = get(),
            notificationViewModel = get()
        )
    }
}