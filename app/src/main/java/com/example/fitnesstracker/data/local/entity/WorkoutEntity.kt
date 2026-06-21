package com.example.fitnesstracker.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "workouts")
data class WorkoutEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0L,
    val type: String,                 // WorkoutType.name
    val durationMinutes: Int,
    val calories: Int,
    val epochDay: Long,               // LocalDate.toEpochDay()
    val notes: String? = null,
    val createdAt: Long = System.currentTimeMillis()
)