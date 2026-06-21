package com.example.fitnesstracker.presentation.workouts

import com.example.fitnesstracker.domain.model.WorkoutType
import java.time.LocalDate

data class WorkoutFormState(
    val isEditMode: Boolean = false,
    val workoutId: Long = -1L,
    val type: WorkoutType = WorkoutType.RUNNING,
    val durationText: String = "",
    val caloriesText: String = "",
    val notes: String = "",
    val date: LocalDate = LocalDate.now(),
    val isSaving: Boolean = false,
    val errorMessage: String? = null,
    val saved: Boolean = false   // flips true after save/delete → screen navigates back
) {
    val canSave: Boolean
        get() = (durationText.toIntOrNull()?.let { it > 0 } == true) &&
                (caloriesText.toIntOrNull()?.let { it >= 0 } == true)
}