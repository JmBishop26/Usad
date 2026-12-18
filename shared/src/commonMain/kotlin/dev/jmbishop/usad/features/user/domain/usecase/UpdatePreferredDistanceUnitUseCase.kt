package dev.jmbishop.usad.features.user.domain.usecase

import dev.jmbishop.usad.core.domain.repository.UserDataRepository
import dev.jmbishop.usad.features.vehicle.domain.enums.DistanceUnit

class UpdatePreferredDistanceUnitUseCase(
    private val userDataRepository: UserDataRepository
) {
    suspend operator fun invoke(unit: DistanceUnit) {
        userDataRepository.updatePreferredDistanceUnit(unit)
    }
}