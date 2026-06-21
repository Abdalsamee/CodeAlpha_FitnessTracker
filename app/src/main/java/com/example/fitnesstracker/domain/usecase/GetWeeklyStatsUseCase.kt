package com.example.fitnesstracker.domain.usecase

import com.example.fitnesstracker.domain.model.DaySummary
import com.example.fitnesstracker.domain.model.WeeklyStats
import com.example.fitnesstracker.domain.repository.StepRepository
import com.example.fitnesstracker.domain.repository.WorkoutRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.combine
import java.time.LocalDate
import javax.inject.Inject

class GetWeeklyStatsUseCase @Inject constructor(
    private val stepRepository: StepRepository,
    private val workoutRepository: WorkoutRepository
) {
    operator fun invoke(endDate: LocalDate = LocalDate.now()): Flow<WeeklyStats> {
        val start = endDate.minusDays(6)   // 7-day window, inclusive
        return combine(
            stepRepository.observeStepsInRange(start, endDate),
            workoutRepository.observeWorkoutsInRange(start, endDate)
        ) { stepsByDate, workouts ->
            val workoutsByDate = workouts.groupBy { it.date }
            val days = (0L..6L).map { offset ->
                val day = start.plusDays(offset)
                val dayWorkouts = workoutsByDate[day].orEmpty()
                DaySummary(
                    date = day,
                    steps = stepsByDate[day] ?: 0,
                    calories = dayWorkouts.sumOf { it.calories },
                    minutes = dayWorkouts.sumOf { it.durationMinutes }
                )
            }
            WeeklyStats(
                totalSteps = days.sumOf { it.steps },
                totalCalories = days.sumOf { it.calories },
                totalMinutes = days.sumOf { it.minutes },
                days = days
            )
        }
    }
}