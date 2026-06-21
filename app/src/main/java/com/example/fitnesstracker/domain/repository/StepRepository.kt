package com.example.fitnesstracker.domain.repository

import kotlinx.coroutines.flow.Flow
import java.time.LocalDate

interface StepRepository {
    /** Today's (or a given day's) persisted step count, reactive. */
    fun observeSteps(date: LocalDate): Flow<Int>

    /** Steps per day across a range: date → step count. */
    fun observeStepsInRange(start: LocalDate, end: LocalDate): Flow<Map<LocalDate, Int>>

    /** Collects the hardware sensor and persists today's steps. Runs until cancelled. */
    suspend fun syncSteps()
}