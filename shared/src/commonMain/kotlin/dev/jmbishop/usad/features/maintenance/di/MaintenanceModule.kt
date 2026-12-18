package dev.jmbishop.usad.features.maintenance.di

import dev.jmbishop.usad.core.data.db.UsadDatabase
import dev.jmbishop.usad.features.maintenance.data.local.dao.MaintenanceDao
import dev.jmbishop.usad.features.maintenance.data.local.dao.MaintenanceRecordDao
import dev.jmbishop.usad.features.maintenance.data.repository_impl.MaintenanceRecordRepositoryImpl
import dev.jmbishop.usad.features.maintenance.data.repository_impl.MaintenanceRepositoryImpl
import dev.jmbishop.usad.features.maintenance.domain.repository.MaintenanceRecordRepository
import dev.jmbishop.usad.features.maintenance.domain.repository.MaintenanceRepository
import dev.jmbishop.usad.features.maintenance.domain.usecase.AddMaintenanceItemUseCase
import dev.jmbishop.usad.features.maintenance.domain.usecase.DeactivateMaintenanceUseCase
import dev.jmbishop.usad.features.maintenance.domain.usecase.ExecuteMaintenanceUseCase
import dev.jmbishop.usad.features.maintenance.domain.usecase.LoadMaintenanceDataUseCase
import dev.jmbishop.usad.features.maintenance.domain.usecase.LoadMaintenanceDetailsUseCase
import dev.jmbishop.usad.features.maintenance.ui.viewmodel.AddMaintenanceViewModel
import dev.jmbishop.usad.features.maintenance.ui.viewmodel.ExecuteMaintenanceViewModel
import dev.jmbishop.usad.features.maintenance.ui.viewmodel.MaintenanceDetailsViewModel
import dev.jmbishop.usad.features.maintenance.ui.viewmodel.MaintenanceViewModel
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module

val maintenanceModule = module {
    single<MaintenanceDao> {
        get<UsadDatabase>().maintenanceDao()
    }

    single<MaintenanceRecordDao> {
        get<UsadDatabase>().maintenanceRecordDao()
    }

    viewModel<MaintenanceViewModel> {
        MaintenanceViewModel(
            loadMaintenanceUseCase = get()
        )
    }

    viewModel<AddMaintenanceViewModel> {
        AddMaintenanceViewModel(
            userDataRepository = get(),
            addMaintenanceItemUseCase = get()
        )
    }

    factory {
        AddMaintenanceItemUseCase(
            maintenanceDao = get(),
            vehicleDao = get(),
            userDataUseCase = get(),
        )
    }


    factory {
        LoadMaintenanceDataUseCase(
            maintenanceRepository = get(),
            observeUserVehiclesUseCase = get()
        )
    }

    single<MaintenanceRepository> {
        MaintenanceRepositoryImpl(
            maintenanceDao = get()
        )
    }

    viewModel<ExecuteMaintenanceViewModel> {
        ExecuteMaintenanceViewModel(
            executeMaintenanceUseCase = get()
        )
    }

    single<MaintenanceRecordRepository> {
        MaintenanceRecordRepositoryImpl(
            maintenanceRecordDao = get()
        )
    }

    factory {
        ExecuteMaintenanceUseCase(
            maintenanceRecordRepository = get()
        )
    }

    viewModel<MaintenanceDetailsViewModel> {
        MaintenanceDetailsViewModel(
            loadMaintenanceDetailsUseCase = get(),
            deactivateMaintenanceUseCase = get(),
            appNotificationService = get()
        )
    }

    factory {
        LoadMaintenanceDetailsUseCase(
            maintenanceRepository = get(),
            observeUserVehiclesUseCase = get(),
            vehicleRepository = get()
        )
    }

    factory {
        DeactivateMaintenanceUseCase(
            maintenanceRepository = get()
        )
    }
}