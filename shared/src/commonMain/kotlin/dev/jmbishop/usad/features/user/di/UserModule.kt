package dev.jmbishop.usad.features.user.di

import dev.jmbishop.usad.features.user.domain.usecase.UpdatePreferredDistanceUnitUseCase
import org.koin.dsl.module

val userModule = module {

    factory {
        UpdatePreferredDistanceUnitUseCase(
            userDataRepository = get()
        )
    }
}