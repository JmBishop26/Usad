package dev.jmbishop.usad.core.di

import dev.jmbishop.usad.core.data.dao.UserDataDao
import dev.jmbishop.usad.core.data.db.UsadDatabase
import dev.jmbishop.usad.core.data.repository_impl.UserDataRepositoryImpl
import dev.jmbishop.usad.core.domain.repository.UserDataRepository
import dev.jmbishop.usad.core.domain.usecase.ObserveUserVehiclesUseCase
import org.koin.dsl.module

val coreModule = module {
    single<UserDataRepository> {
        UserDataRepositoryImpl(
            userDataDao = get()
        )
    }

    single<UserDataDao> {
        get<UsadDatabase>().userDataDao()
    }

    factory {
        ObserveUserVehiclesUseCase(
            userDataRepository = get(),
            vehicleRepository = get()
        )
    }
}