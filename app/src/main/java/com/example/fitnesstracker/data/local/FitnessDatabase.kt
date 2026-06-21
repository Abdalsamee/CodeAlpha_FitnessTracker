package com.example.fitnesstracker.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.fitnesstracker.data.local.dao.GoalDao
import com.example.fitnesstracker.data.local.dao.StepDao
import com.example.fitnesstracker.data.local.dao.WorkoutDao
import com.example.fitnesstracker.data.local.entity.DailyStepEntity
import com.example.fitnesstracker.data.local.entity.GoalEntity
import com.example.fitnesstracker.data.local.entity.WorkoutEntity

@Database(
    entities = [
        WorkoutEntity::class,
        DailyStepEntity::class,
        GoalEntity::class
    ],
    version = 1,
    exportSchema = false
)
abstract class FitnessDatabase : RoomDatabase() {
    abstract fun workoutDao(): WorkoutDao
    abstract fun stepDao(): StepDao
    abstract fun goalDao(): GoalDao

    companion object {
        const val NAME = "fitness.db"
    }
}