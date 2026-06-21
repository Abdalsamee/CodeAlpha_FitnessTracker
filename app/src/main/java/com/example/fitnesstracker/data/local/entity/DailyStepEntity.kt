package com.example.fitnesstracker.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "daily_steps")
data class DailyStepEntity(
    @PrimaryKey val epochDay: Long,   // one row per calendar day
    val steps: Int,                   // computed steps for the day
    val sensorBaseline: Long,         // raw TYPE_STEP_COUNTER value at day start
    val lastSensorValue: Long         // last raw reading (reboot detection)
)