package com.example.fitnesstracker.presentation.goals

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.fitnesstracker.domain.model.Goals
import com.example.fitnesstracker.domain.usecase.ObserveGoalsUseCase
import com.example.fitnesstracker.domain.usecase.SetGoalsUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class GoalsViewModel @Inject constructor(
    observeGoals: ObserveGoalsUseCase,
    private val setGoals: SetGoalsUseCase
) : ViewModel() {

    private val _state = MutableStateFlow(GoalsState())
    val state: StateFlow<GoalsState> = _state.asStateFlow()

    init {
        viewModelScope.launch {
            observeGoals().collect { goals ->
                // Seed once; afterwards the user's edits own the state.
                _state.update { s ->
                    if (s.initialized) s
                    else s.copy(
                        initialized = true,
                        stepGoal = goals.stepGoal,
                        calorieGoal = goals.calorieGoal,
                        workoutMinutesGoal = goals.workoutMinutesGoal
                    )
                }
            }
        }
    }

    fun onStepGoalChange(value: Int) = _state.update { it.copy(stepGoal = value, saved = false) }
    fun onCalorieGoalChange(value: Int) = _state.update { it.copy(calorieGoal = value, saved = false) }
    fun onMinutesGoalChange(value: Int) = _state.update { it.copy(workoutMinutesGoal = value, saved = false) }

    fun save() {
        viewModelScope.launch {
            val s = _state.value
            setGoals(Goals(s.stepGoal, s.calorieGoal, s.workoutMinutesGoal))
            _state.update { it.copy(saved = true) }
        }
    }
}