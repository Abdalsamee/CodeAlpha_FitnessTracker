package com.example.fitnesstracker.domain.repository

import com.example.fitnesstracker.domain.model.Workout
import kotlinx.coroutines.flow.Flow
import java.time.LocalDate

interface WorkoutRepository {
    fun observeWorkouts(): Flow<List<Workout>>
    fun observeWorkoutsByDate(date: LocalDate): Flow<List<Workout>>
    fun observeWorkoutsInRange(start: LocalDate, end: LocalDate): Flow<List<Workout>>
    suspend fun addWorkout(workout: Workout)
    suspend fun updateWorkout(workout: Workout)
    suspend fun deleteWorkout(id: Long)
    suspend fun getWorkout(id: Long): Workout?
}