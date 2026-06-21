package com.example.fitnesstracker.presentation.workouts

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.fitnesstracker.core.navigation.Destination
import com.example.fitnesstracker.domain.model.Workout
import com.example.fitnesstracker.domain.model.WorkoutType
import com.example.fitnesstracker.domain.usecase.AddWorkoutUseCase
import com.example.fitnesstracker.domain.usecase.DeleteWorkoutUseCase
import com.example.fitnesstracker.domain.usecase.GetWorkoutByIdUseCase
import com.example.fitnesstracker.domain.usecase.UpdateWorkoutUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import java.time.LocalDate
import javax.inject.Inject

@HiltViewModel
class WorkoutFormViewModel @Inject constructor(
    savedStateHandle: SavedStateHandle,
    private val getWorkoutById: GetWorkoutByIdUseCase,
    private val addWorkout: AddWorkoutUseCase,
    private val updateWorkout: UpdateWorkoutUseCase,
    private val deleteWorkout: DeleteWorkoutUseCase
) : ViewModel() {

    private val workoutId: Long =
        savedStateHandle.get<Long>(Destination.WorkoutForm.ARG_WORKOUT_ID) ?: -1L

    private val _state = MutableStateFlow(
        WorkoutFormState(isEditMode = workoutId > 0, workoutId = workoutId)
    )
    val state: StateFlow<WorkoutFormState> = _state.asStateFlow()

    init {
        if (workoutId > 0) loadWorkout(workoutId)
    }

    private fun loadWorkout(id: Long) {
        viewModelScope.launch {
            getWorkoutById(id)?.let { w ->
                _state.update {
                    it.copy(
                        type = w.type,
                        durationText = w.durationMinutes.toString(),
                        caloriesText = w.calories.toString(),
                        notes = w.notes.orEmpty(),
                        date = w.date
                    )
                }
            }
        }
    }

    fun onTypeChange(type: WorkoutType) = _state.update { it.copy(type = type) }
    fun onDurationChange(v: String) = _state.update { it.copy(durationText = v.filter(Char::isDigit)) }
    fun onCaloriesChange(v: String) = _state.update { it.copy(caloriesText = v.filter(Char::isDigit)) }
    fun onNotesChange(v: String) = _state.update { it.copy(notes = v) }
    fun onDateChange(date: LocalDate) = _state.update { it.copy(date = date) }

    fun save() {
        val s = _state.value
        val duration = s.durationText.toIntOrNull()
        val calories = s.caloriesText.toIntOrNull()
        if (duration == null || duration <= 0 || calories == null || calories < 0) {
            _state.update { it.copy(errorMessage = "Enter a valid duration and calories") }
            return
        }
        viewModelScope.launch {
            _state.update { it.copy(isSaving = true, errorMessage = null) }
            val workout = Workout(
                id = if (s.isEditMode) s.workoutId else 0L,
                type = s.type,
                durationMinutes = duration,
                calories = calories,
                date = s.date,
                notes = s.notes.ifBlank { null }
            )
            if (s.isEditMode) updateWorkout(workout) else addWorkout(workout)
            _state.update { it.copy(isSaving = false, saved = true) }
        }
    }

    fun delete() {
        val s = _state.value
        if (!s.isEditMode) return
        viewModelScope.launch {
            deleteWorkout(s.workoutId)
            _state.update { it.copy(saved = true) }
        }
    }
}