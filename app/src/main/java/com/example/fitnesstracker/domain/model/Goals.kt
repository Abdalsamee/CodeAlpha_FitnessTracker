package com.example.fitnesstracker.domain.model

data class Goals(
    val stepGoal: Int,
    val calorieGoal: Int,
    val workoutMinutesGoal: Int
) {
    companion object {
        val DEFAULT = Goals(stepGoal = 8000, calorieGoal = 500, workoutMinutesGoal = 30)
    }
}