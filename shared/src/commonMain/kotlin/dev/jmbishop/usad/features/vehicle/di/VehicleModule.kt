package dev.jmbishop.usad.features.vehicle.di

import dev.jmbishop.usad.core.data.db.UsadDatabase
import dev.jmbishop.usad.features.vehicle.adjust_odometer.ui.AdjustOdometerViewModel
import dev.jmbishop.usad.features.vehicle.create.ui.AddVehicleViewModel
import dev.jmbishop.usad.features.vehicle.data.local.dao.OdometerHistoryDao
import dev.jmbishop.usad.features.vehicle.data.local.dao.VehicleDao
import dev.jmbishop.usad.features.vehicle.data.local.dao.VehicleTypeDao
import dev.jmbishop.usad.features.vehicle.data.local.transaction.VehicleTransaction
import dev.jmbishop.usad.features.vehicle.data.repository_impl.VehicleRepositoryImpl
import dev.jmbishop.usad.features.vehicle.data.repository_impl.VehicleTypeRepositoryImpl
import dev.jmbishop.usad.features.vehicle.display.ui.VehicleViewModel
import dev.jmbishop.usad.features.vehicle.domain.repository.VehicleRepository
import dev.jmbishop.usad.features.vehicle.domain.repository.VehicleTypeRepository
import dev.jmbishop.usad.features.vehicle.domain.usecase.AddVehicleUseCase
import dev.jmbishop.usad.features.vehicle.domain.usecase.AdjustVehicleOdometerUseCase
import dev.jmbishop.usad.features.vehicle.domain.usecase.LoadVehicleUseCase
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module

val vehicleModule = module {

    single<VehicleDao> {
        get<UsadDatabase>().vehicleDao()
    }

    single<OdometerHistoryDao> {
        get<UsadDatabase>().odometerHistoryDao()
    }

    viewModel {
        AddVehicleViewModel(
            vehicleTypeRepository = get(),
            addVehicleUseCase = get()
        )
    }

    single<VehicleTypeRepository> {
        VehicleTypeRepositoryImpl(
            vehicleTypeDao = get()
        )
    }

    single<VehicleTypeDao> {
        get<UsadDatabase>().vehicleTypeDao()
    }

    factory {
        AddVehicleUseCase(
            userDataRepository = get(),
            vehicleRepository = get(),
        )
    }

    single<VehicleRepository> {
        VehicleRepositoryImpl(
            vehicleDao = get(),
            vehicleTransaction = get()
        )
    }

    single<VehicleTransaction> {
        VehicleTransaction(
            database = get(),
            vehicleDao = get(),
            userDataDao = get(),
            maintenanceDao = get(),
            odometerHistoryDao = get()
        )
    }

    viewModel {
        VehicleViewModel(
            loadVehicleUseCase = get()
        )
    }

    factory {
        LoadVehicleUseCase(
            userVehiclesUseCase = get(),
            vehicleRepository = get()
        )
    }


    viewModel<AdjustOdometerViewModel> {
        AdjustOdometerViewModel(
            vehicleRepository = get(),
            observeUserVehiclesUseCase = get(),
            adjustVehicleOdometerUseCase = get()
        )
    }

    factory {
        AdjustVehicleOdometerUseCase(
            observeUserVehiclesUseCase = get(),
            vehicleTransaction = get()
        )
    }
}