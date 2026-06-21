package com.example.fitnesstracker.presentation.goals

import com.example.fitnesstracker.domain.model.Goals

data class GoalsState(
    val initialized: Boolean = false,
    val stepGoal: Int = Goals.DEFAULT.stepGoal,
    val calorieGoal: Int = Goals.DEFAULT.calorieGoal,
    val workoutMinutesGoal: Int = Goals.DEFAULT.workoutMinutesGoal,
    val saved: Boolean = false
)