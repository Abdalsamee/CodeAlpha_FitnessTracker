package com.example.fitnesstracker.domain.model

import java.time.LocalDate

data class DaySummary(
    val date: LocalDate,
    val steps: Int,
    val calories: Int,
    val minutes: Int
)