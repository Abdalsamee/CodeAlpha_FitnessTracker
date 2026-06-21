package com.example.fitnesstracker.domain.usecase

import com.example.fitnesstracker.domain.model.Workout
import com.example.fitnesstracker.domain.repository.WorkoutRepository
import javax.inject.Inject

class UpdateWorkoutUseCase @Inject constructor(
    private val repository: WorkoutRepository
) {
    suspend operator fun invoke(workout: Workout) = repository.updateWorkout(workout)
}