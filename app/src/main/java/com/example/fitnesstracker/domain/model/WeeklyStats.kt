package com.example.fitnesstracker.domain.model

data class WeeklyStats(
    val totalSteps: Int,
    val totalCalories: Int,
    val totalMinutes: Int,
    val days: List<DaySummary>   // oldest → newest, 7 entries
)