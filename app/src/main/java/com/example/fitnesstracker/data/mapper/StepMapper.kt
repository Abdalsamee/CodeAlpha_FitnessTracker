package com.example.fitnesstracker.data.mapper

import com.example.fitnesstracker.core.util.toLocalDate
import com.example.fitnesstracker.data.local.entity.DailyStepEntity
import java.time.LocalDate

/** Range rows → date-keyed step counts, for weekly stats. */
fun List<DailyStepEntity>.toStepsByDate(): Map<LocalDate, Int> =
    associate { it.epochDay.toLocalDate() to it.steps }