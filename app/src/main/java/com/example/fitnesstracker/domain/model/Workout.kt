package com.example.fitnesstracker.domain.model

import java.time.LocalDate

data class Workout(
    val id: Long = 0L,
    val type: WorkoutType,
    val durationMinutes: Int,
    val calories: Int,
    val date: LocalDate,
    val notes: String? = null
)