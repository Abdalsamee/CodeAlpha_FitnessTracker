package com.example.fitnesstracker.domain.usecase

import com.example.fitnesstracker.domain.model.Goals
import com.example.fitnesstracker.domain.repository.GoalRepository
import javax.inject.Inject

class SetGoalsUseCase @Inject constructor(
    private val repository: GoalRepository
) {
    suspend operator fun invoke(goals: Goals) = repository.setGoals(goals)
}