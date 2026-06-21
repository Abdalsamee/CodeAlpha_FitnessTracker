package com.example.fitnesstracker.domain.usecase

import com.example.fitnesstracker.domain.repository.WorkoutRepository
import javax.inject.Inject

class DeleteWorkoutUseCase @Inject constructor(
    private val repository: WorkoutRepository
) {
    suspend operator fun invoke(id: Long) = repository.deleteWorkout(id)
}