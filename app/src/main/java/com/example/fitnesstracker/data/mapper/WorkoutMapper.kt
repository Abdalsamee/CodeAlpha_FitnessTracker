package com.example.fitnesstracker.data.mapper

import com.example.fitnesstracker.core.util.toLocalDate
import com.example.fitnesstracker.data.local.entity.WorkoutEntity
import com.example.fitnesstracker.domain.model.Workout
import com.example.fitnesstracker.domain.model.WorkoutType

fun WorkoutEntity.toDomain(): Workout = Workout(
    id = id,
    type = runCatching { WorkoutType.valueOf(type) }.getOrDefault(WorkoutType.OTHER),
    durationMinutes = durationMinutes,
    calories = calories,
    date = epochDay.toLocalDate(),
    notes = notes
)

fun Workout.toEntity(): WorkoutEntity = WorkoutEntity(
    id = id,
    type = type.name,
    durationMinutes = durationMinutes,
    calories = calories,
    epochDay = date.toEpochDay(),
    notes = notes
)