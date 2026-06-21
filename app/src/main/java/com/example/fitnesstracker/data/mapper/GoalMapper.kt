package com.example.fitnesstracker.data.mapper

import com.example.fitnesstracker.data.local.entity.GoalEntity
import com.example.fitnesstracker.domain.model.Goals

fun GoalEntity.toDomain(): Goals = Goals(
    stepGoal = stepGoal,
    calorieGoal = calorieGoal,
    workoutMinutesGoal = workoutMinutesGoal
)

fun Goals.toEntity(): GoalEntity = GoalEntity(
    id = GoalEntity.SINGLE_ROW_ID,
    stepGoal = stepGoal,
    calorieGoal = calorieGoal,
    workoutMinutesGoal = workoutMinutesGoal
)