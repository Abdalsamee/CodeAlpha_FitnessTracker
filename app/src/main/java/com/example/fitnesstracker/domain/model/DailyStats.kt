package com.example.fitnesstracker.domain.model

import java.time.LocalDate

data class DailyStats(
    val date: LocalDate,
    val steps: Int,
    val workoutCount: Int,
    val totalCalories: Int,
    val totalDurationMinutes: Int
)