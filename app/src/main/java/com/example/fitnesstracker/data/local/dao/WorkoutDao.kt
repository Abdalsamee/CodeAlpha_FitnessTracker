package com.example.fitnesstracker.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.example.fitnesstracker.data.local.entity.WorkoutEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface WorkoutDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(workout: WorkoutEntity): Long

    @Update
    suspend fun update(workout: WorkoutEntity)

    @Query("DELETE FROM workouts WHERE id = :id")
    suspend fun deleteById(id: Long)

    @Query("SELECT * FROM workouts ORDER BY epochDay DESC, createdAt DESC")
    fun observeAll(): Flow<List<WorkoutEntity>>

    @Query("SELECT * FROM workouts WHERE epochDay = :epochDay ORDER BY createdAt DESC")
    fun observeByDate(epochDay: Long): Flow<List<WorkoutEntity>>

    @Query("SELECT * FROM workouts WHERE id = :id")
    suspend fun getById(id: Long): WorkoutEntity?

    @Query(
        "SELECT * FROM workouts WHERE epochDay BETWEEN :startEpochDay AND :endEpochDay " +
                "ORDER BY epochDay ASC"
    )
    fun observeInRange(startEpochDay: Long, endEpochDay: Long): Flow<List<WorkoutEntity>>
}
