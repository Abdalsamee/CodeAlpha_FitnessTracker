package com.example.fitnesstracker.data.local.dao

import androidx.room.Dao
import androidx.room.Query
import androidx.room.Upsert
import com.example.fitnesstracker.data.local.entity.GoalEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface GoalDao {

    @Upsert
    suspend fun upsert(goal: GoalEntity)

    // Single-row table: id is always 0
    @Query("SELECT * FROM goals WHERE id = 0")
    fun observeGoals(): Flow<GoalEntity?>

    @Query("SELECT * FROM goals WHERE id = 0")
    suspend fun getGoals(): GoalEntity?
}