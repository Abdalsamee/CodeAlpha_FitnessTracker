package com.example.fitnesstracker.domain.repository

import com.example.fitnesstracker.domain.model.Goals
import kotlinx.coroutines.flow.Flow

interface GoalRepository {
    fun observeGoals(): Flow<Goals>   // emits Goals.DEFAULT when nothing is stored yet
    suspend fun setGoals(goals: Goals)
}