package com.example.fitnesstracker.domain.usecase

import com.example.fitnesstracker.domain.model.Goals
import com.example.fitnesstracker.domain.repository.GoalRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class ObserveGoalsUseCase @Inject constructor(
    private val repository: GoalRepository
) {
    operator fun invoke(): Flow<Goals> = repository.observeGoals()
}