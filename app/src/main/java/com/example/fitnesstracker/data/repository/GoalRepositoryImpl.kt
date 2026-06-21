package com.example.fitnesstracker.data.repository

import com.example.fitnesstracker.data.local.dao.GoalDao
import com.example.fitnesstracker.data.mapper.toDomain
import com.example.fitnesstracker.data.mapper.toEntity
import com.example.fitnesstracker.domain.model.Goals
import com.example.fitnesstracker.domain.repository.GoalRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class GoalRepositoryImpl @Inject constructor(
    private val goalDao: GoalDao
) : GoalRepository {

    override fun observeGoals(): Flow<Goals> =
        goalDao.observeGoals().map { it?.toDomain() ?: Goals.DEFAULT }

    override suspend fun setGoals(goals: Goals) {
        goalDao.upsert(goals.toEntity())
    }
}