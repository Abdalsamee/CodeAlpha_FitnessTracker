package com.example.fitnesstracker.presentation.history

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.fitnesstracker.domain.model.Workout
import com.example.fitnesstracker.domain.usecase.AddWorkoutUseCase
import com.example.fitnesstracker.domain.usecase.DeleteWorkoutUseCase
import com.example.fitnesstracker.domain.usecase.ObserveWorkoutsUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import java.time.LocalDate
import java.time.format.DateTimeFormatter
import javax.inject.Inject

@HiltViewModel
class HistoryViewModel @Inject constructor(
    observeWorkouts: ObserveWorkoutsUseCase,
    private val deleteWorkout: DeleteWorkoutUseCase,
    private val addWorkout: AddWorkoutUseCase
) : ViewModel() {

    val state: StateFlow<HistoryState> =
        observeWorkouts()
            .map { buildState(it) }
            .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), HistoryState())

    private val _undoEvents = MutableSharedFlow<Workout>(extraBufferCapacity = 1)
    val undoEvents = _undoEvents.asSharedFlow()

    fun onDelete(workout: Workout) {
        viewModelScope.launch {
            deleteWorkout(workout.id)
            _undoEvents.emit(workout)
        }
    }

    fun undoDelete(workout: Workout) {
        viewModelScope.launch { addWorkout(workout) }   // REPLACE keeps the same id
    }

    private fun buildState(workouts: List<Workout>): HistoryState {
        val today = LocalDate.now()
        val sections = workouts
            .groupBy { it.date }
            .toSortedMap(compareByDescending { it })
            .map { (date, list) -> WorkoutSection(sectionLabel(date, today), date, list) }
        return HistoryState(isLoading = false, sections = sections, totalCount = workouts.size)
    }

    private fun sectionLabel(date: LocalDate, today: LocalDate): String = when (date) {
        today -> "Today"
        today.minusDays(1) -> "Yesterday"
        else -> date.format(DateTimeFormatter.ofPattern("EEEE, MMM d"))
    }
}