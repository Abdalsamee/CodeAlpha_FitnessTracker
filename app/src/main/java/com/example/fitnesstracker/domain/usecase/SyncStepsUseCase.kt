package com.example.fitnesstracker.domain.usecase

import com.example.fitnesstracker.domain.repository.StepRepository
import javax.inject.Inject

class SyncStepsUseCase @Inject constructor(
    private val stepRepository: StepRepository
) {
    suspend operator fun invoke() = stepRepository.syncSteps()
}