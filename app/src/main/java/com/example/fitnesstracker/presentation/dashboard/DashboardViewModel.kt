package com.example.fitnesstracker.presentation.dashboard

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.fitnesstracker.domain.usecase.GetDashboardSummaryUseCase
import com.example.fitnesstracker.domain.usecase.ObserveGoalsUseCase
import com.example.fitnesstracker.domain.usecase.SyncStepsUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class DashboardViewModel @Inject constructor(
    getDashboardSummary: GetDashboardSummaryUseCase,
    observeGoals: ObserveGoalsUseCase,
    private val syncSteps: SyncStepsUseCase
) : ViewModel() {

    private val permissionGranted = MutableStateFlow(false)

    val state: StateFlow<DashboardState> =
        combine(
            getDashboardSummary(),
            observeGoals(),
            permissionGranted
        ) { stats, goals, granted ->
            DashboardState(
                isLoading = false,
                steps = stats.steps,
                workoutCount = stats.workoutCount,
                totalCalories = stats.totalCalories,
                totalDurationMinutes = stats.totalDurationMinutes,
                goals = goals,
                hasActivityPermission = granted
            )
        }.stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5_000),
            initialValue = DashboardState()
        )

    private var syncJob: Job? = null

    /** Called by the screen once permission is known to be granted. */
    fun onPermissionResult(granted: Boolean) {
        permissionGranted.value = granted
        if (granted && syncJob == null) {
            syncJob = viewModelScope.launch { syncSteps() }
        }
    }
}