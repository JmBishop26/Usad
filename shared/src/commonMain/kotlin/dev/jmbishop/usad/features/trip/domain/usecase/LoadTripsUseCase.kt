package dev.jmbishop.usad.features.trip.domain.usecase

import dev.jmbishop.usad.core.domain.usecase.ObserveUserVehiclesUseCase
import dev.jmbishop.usad.features.trip.domain.model.TripUIDataModel
import dev.jmbishop.usad.features.trip.domain.repository.TripRepository
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.map

class LoadTripsUseCase(
    private val userVehiclesUseCase: ObserveUserVehiclesUseCase,
    private val tripRepository: TripRepository,
) {

    @OptIn(ExperimentalCoroutinesApi::class)
    operator fun invoke(): Flow<TripUIDataModel> {
        return userVehiclesUseCase.invoke()
            .flatMapLatest { userVehicles ->
                val activeVehicle = userVehicles.activeVehicle
                val preferredDistanceUnit =
                    userVehicles.userData.preferredDistanceUnit

                tripRepository.observeTripList(activeVehicle.id)
                    .map { modelList ->
                        TripUIDataModel(
                            tripModelList = modelList,
                            preferredDistanceUnit = preferredDistanceUnit
                        )
                    }
            }
    }
}