package com.example.fitnesstracker.domain.usecase

import com.example.fitnesstracker.domain.model.DailyStats
import com.example.fitnesstracker.domain.repository.StepRepository
import com.example.fitnesstracker.domain.repository.WorkoutRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.combine
import java.time.LocalDate
import javax.inject.Inject

class GetDashboardSummaryUseCase @Inject constructor(
    private val stepRepository: StepRepository,
    private val workoutRepository: WorkoutRepository
) {
    operator fun invoke(date: LocalDate = LocalDate.now()): Flow<DailyStats> =
        combine(
            stepRepository.observeSteps(date),
            workoutRepository.observeWorkoutsByDate(date)
        ) { steps, workouts ->
            DailyStats(
                date = date,
                steps = steps,
                workoutCount = workouts.size,
                totalCalories = workouts.sumOf { it.calories },
                totalDurationMinutes = workouts.sumOf { it.durationMinutes }
            )
        }
}