package com.example.fitnesstracker.di

import android.content.Context
import androidx.room.Room
import com.example.fitnesstracker.data.local.FitnessDatabase
import com.example.fitnesstracker.data.local.dao.GoalDao
import com.example.fitnesstracker.data.local.dao.StepDao
import com.example.fitnesstracker.data.local.dao.WorkoutDao
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {

    @Provides
    @Singleton
    fun provideDatabase(@ApplicationContext context: Context): FitnessDatabase =
        Room.databaseBuilder(
            context,
            FitnessDatabase::class.java,
            FitnessDatabase.NAME
        )
            .fallbackToDestructiveMigration(dropAllTables = true)
            .build()

    @Provides
    fun provideWorkoutDao(db: FitnessDatabase): WorkoutDao = db.workoutDao()

    @Provides
    fun provideStepDao(db: FitnessDatabase): StepDao = db.stepDao()

    @Provides
    fun provideGoalDao(db: FitnessDatabase): GoalDao = db.goalDao()
}