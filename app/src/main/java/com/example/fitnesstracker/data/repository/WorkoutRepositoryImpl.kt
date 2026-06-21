package com.example.fitnesstracker.data.repository

import com.example.fitnesstracker.data.local.dao.WorkoutDao
import com.example.fitnesstracker.data.mapper.toDomain
import com.example.fitnesstracker.data.mapper.toEntity
import com.example.fitnesstracker.domain.model.Workout
import com.example.fitnesstracker.domain.repository.WorkoutRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import java.time.LocalDate
import javax.inject.Inject

class WorkoutRepositoryImpl @Inject constructor(
    private val workoutDao: WorkoutDao
) : WorkoutRepository {

    override fun observeWorkouts(): Flow<List<Workout>> =
        workoutDao.observeAll().map { rows -> rows.map { it.toDomain() } }

    override fun observeWorkoutsByDate(date: LocalDate): Flow<List<Workout>> =
        workoutDao.observeByDate(date.toEpochDay()).map { rows -> rows.map { it.toDomain() } }

    override fun observeWorkoutsInRange(start: LocalDate, end: LocalDate): Flow<List<Workout>> =
        workoutDao.observeInRange(start.toEpochDay(), end.toEpochDay())
            .map { rows -> rows.map { it.toDomain() } }

    override suspend fun addWorkout(workout: Workout) {
        workoutDao.insert(workout.toEntity())
    }

    override suspend fun updateWorkout(workout: Workout) {
        workoutDao.update(workout.toEntity())
    }

    override suspend fun deleteWorkout(id: Long) {
        workoutDao.deleteById(id)
    }
    override suspend fun getWorkout(id: Long): Workout? =
        workoutDao.getById(id)?.toDomain()
}