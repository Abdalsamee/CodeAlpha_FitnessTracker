package com.example.fitnesstracker.domain.usecase

import com.example.fitnesstracker.domain.repository.StepRepository
import kotlinx.coroutines.flow.Flow
import java.time.LocalDate
import javax.inject.Inject

class ObserveTodayStepsUseCase @Inject constructor(
    private val stepRepository: StepRepository
) {
    operator fun invoke(): Flow<Int> = stepRepository.observeSteps(LocalDate.now())
}