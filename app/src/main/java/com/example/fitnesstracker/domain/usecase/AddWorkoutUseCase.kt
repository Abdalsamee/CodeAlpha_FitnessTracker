package com.example.fitnesstracker.domain.usecase

import com.example.fitnesstracker.domain.model.Workout
import com.example.fitnesstracker.domain.repository.WorkoutRepository
import javax.inject.Inject

class AddWorkoutUseCase @Inject constructor(
    private val repository: WorkoutRepository
) {
    suspend operator fun invoke(workout: Workout) {
        require(workout.durationMinutes >= 0) { "Duration cannot be negative" }
        require(workout.calories >= 0) { "Calories cannot be negative" }
        repository.addWorkout(workout)
    }
}