package com.example.fitnesstracker.domain.usecase

import com.example.fitnesstracker.domain.model.Workout
import com.example.fitnesstracker.domain.repository.WorkoutRepository
import javax.inject.Inject

class GetWorkoutByIdUseCase @Inject constructor(
    private val repository: WorkoutRepository
) {
    suspend operator fun invoke(id: Long): Workout? = repository.getWorkout(id)
}