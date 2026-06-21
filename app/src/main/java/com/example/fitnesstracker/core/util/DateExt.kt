package com.example.fitnesstracker.core.util

import java.time.LocalDate

/** Stored epochDay (Long) → LocalDate. The reverse uses LocalDate.toEpochDay() directly. */
fun Long.toLocalDate(): LocalDate = LocalDate.ofEpochDay(this)