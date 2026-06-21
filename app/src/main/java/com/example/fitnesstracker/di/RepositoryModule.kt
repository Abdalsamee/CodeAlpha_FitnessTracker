package com.example.fitnesstracker.di

import com.example.fitnesstracker.data.repository.GoalRepositoryImpl
import com.example.fitnesstracker.data.repository.StepRepositoryImpl
import com.example.fitnesstracker.data.repository.WorkoutRepositoryImpl
import com.example.fitnesstracker.domain.repository.GoalRepository
import com.example.fitnesstracker.domain.repository.StepRepository
import com.example.fitnesstracker.domain.repository.WorkoutRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {

    @Binds
    @Singleton
    abstract fun bindWorkoutRepository(impl: WorkoutRepositoryImpl): WorkoutRepository

    @Binds
    @Singleton
    abstract fun bindStepRepository(impl: StepRepositoryImpl): StepRepository

    @Binds
    @Singleton
    abstract fun bindGoalRepository(impl: GoalRepositoryImpl): GoalRepository
}