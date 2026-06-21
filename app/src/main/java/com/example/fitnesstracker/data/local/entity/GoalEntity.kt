package com.example.fitnesstracker.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "goals")
data class GoalEntity(
    @PrimaryKey val id: Int = SINGLE_ROW_ID,   // always 0 → exactly one row
    val stepGoal: Int,
    val calorieGoal: Int,
    val workoutMinutesGoal: Int
) {
    companion object { const val SINGLE_ROW_ID = 0 }
}