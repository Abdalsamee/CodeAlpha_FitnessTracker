package com.example.fitnesstracker.data.repository

import com.example.fitnesstracker.data.local.dao.StepDao
import com.example.fitnesstracker.data.local.entity.DailyStepEntity
import com.example.fitnesstracker.data.mapper.toStepsByDate
import com.example.fitnesstracker.data.sensor.StepSensorSource
import com.example.fitnesstracker.domain.repository.StepRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import java.time.LocalDate
import javax.inject.Inject

class StepRepositoryImpl @Inject constructor(
    private val stepDao: StepDao,
    private val sensorSource: StepSensorSource
) : StepRepository {

    override fun observeSteps(date: LocalDate): Flow<Int> =
        stepDao.observeByDate(date.toEpochDay()).map { it?.steps ?: 0 }

    override fun observeStepsInRange(start: LocalDate, end: LocalDate): Flow<Map<LocalDate, Int>> =
        stepDao.observeInRange(start.toEpochDay(), end.toEpochDay()).map { it.toStepsByDate() }

    override suspend fun syncSteps() {
        // Collects until the calling scope is cancelled (e.g. screen leaves STARTED).
        sensorSource.stepUpdates().collect { raw -> persistReading(raw) }
    }

    private suspend fun persistReading(raw: Long) {
        val today = LocalDate.now().toEpochDay()
        val existing = stepDao.getByDate(today)

        val row = when {
            // First reading today → this raw value becomes the baseline.
            existing == null -> DailyStepEntity(
                epochDay = today,
                steps = 0,
                sensorBaseline = raw,
                lastSensorValue = raw
            )

            // Counter went backwards → device rebooted. Keep prior steps, re-baseline
            // so the running total stays continuous.
            raw < existing.lastSensorValue -> DailyStepEntity(
                epochDay = today,
                steps = existing.steps,
                sensorBaseline = raw - existing.steps,
                lastSensorValue = raw
            )

            // Normal case.
            else -> DailyStepEntity(
                epochDay = today,
                steps = (raw - existing.sensorBaseline).toInt(),
                sensorBaseline = existing.sensorBaseline,
                lastSensorValue = raw
            )
        }
        stepDao.upsert(row)
    }
}