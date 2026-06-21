package com.example.fitnesstracker.presentation.statistics

import com.example.fitnesstracker.domain.model.WeeklyStats

enum class Metric { STEPS, CALORIES, MINUTES }

data class StatisticsState(
    val isLoading: Boolean = true,
    val weekly: WeeklyStats = WeeklyStats(0, 0, 0, emptyList()),
    val selectedMetric: Metric = Metric.STEPS
)