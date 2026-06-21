package com.example.fitnesstracker.domain.usecase

import com.example.fitnesstracker.domain.model.Workout
import com.example.fitnesstracker.domain.repository.WorkoutRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class ObserveWorkoutsUseCase @Inject constructor(
    private val repository: WorkoutRepository
) {
    operator fun invoke(): Flow<List<Workout>> = repository.observeWorkouts()
}