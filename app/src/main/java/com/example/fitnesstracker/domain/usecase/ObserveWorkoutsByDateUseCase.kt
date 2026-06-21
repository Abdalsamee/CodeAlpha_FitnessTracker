package com.example.fitnesstracker.domain.usecase

import com.example.fitnesstracker.domain.model.Workout
import com.example.fitnesstracker.domain.repository.WorkoutRepository
import kotlinx.coroutines.flow.Flow
import java.time.LocalDate
import javax.inject.Inject

class ObserveWorkoutsByDateUseCase @Inject constructor(
    private val repository: WorkoutRepository
) {
    operator fun invoke(date: LocalDate): Flow<List<Workout>> =
        repository.observeWorkoutsByDate(date)
}