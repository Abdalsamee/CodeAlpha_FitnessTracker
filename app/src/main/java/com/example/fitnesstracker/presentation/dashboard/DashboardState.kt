package com.example.fitnesstracker.presentation.dashboard

import com.example.fitnesstracker.domain.model.Goals

data class DashboardState(
    val isLoading: Boolean = true,
    val steps: Int = 0,
    val workoutCount: Int = 0,
    val totalCalories: Int = 0,
    val totalDurationMinutes: Int = 0,
    val goals: Goals = Goals.DEFAULT,
    val hasActivityPermission: Boolean = false
) {
    val stepProgress: Float get() = fraction(steps, goals.stepGoal)
    val calorieProgress: Float get() = fraction(totalCalories, goals.calorieGoal)
    val durationProgress: Float get() = fraction(totalDurationMinutes, goals.workoutMinutesGoal)
}

private fun fraction(value: Int, goal: Int): Float =
    if (goal <= 0) 0f else (value.toFloat() / goal).coerceIn(0f, 1f)