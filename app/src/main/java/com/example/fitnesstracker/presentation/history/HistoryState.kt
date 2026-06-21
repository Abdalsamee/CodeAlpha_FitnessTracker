package com.example.fitnesstracker.presentation.history

import com.example.fitnesstracker.domain.model.Workout
import java.time.LocalDate

data class HistoryState(
    val isLoading: Boolean = true,
    val sections: List<WorkoutSection> = emptyList(),
    val totalCount: Int = 0
)

data class WorkoutSection(
    val label: String,
    val date: LocalDate,
    val workouts: List<Workout>
)