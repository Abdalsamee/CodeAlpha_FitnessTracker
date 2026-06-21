package com.example.fitnesstracker.data.local.dao

import androidx.room.Dao
import androidx.room.Query
import androidx.room.Upsert
import com.example.fitnesstracker.data.local.entity.DailyStepEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface StepDao {

    @Upsert
    suspend fun upsert(entity: DailyStepEntity)

    @Query("SELECT * FROM daily_steps WHERE epochDay = :epochDay")
    suspend fun getByDate(epochDay: Long): DailyStepEntity?

    @Query("SELECT * FROM daily_steps WHERE epochDay = :epochDay")
    fun observeByDate(epochDay: Long): Flow<DailyStepEntity?>

    @Query(
        "SELECT * FROM daily_steps WHERE epochDay BETWEEN :startEpochDay AND :endEpochDay " +
                "ORDER BY epochDay ASC"
    )
    fun observeInRange(startEpochDay: Long, endEpochDay: Long): Flow<List<DailyStepEntity>>
}