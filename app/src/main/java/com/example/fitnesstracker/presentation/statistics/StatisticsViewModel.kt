package com.example.fitnesstracker.presentation.statistics

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.fitnesstracker.domain.usecase.GetWeeklyStatsUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import javax.inject.Inject

@HiltViewModel
class StatisticsViewModel @Inject constructor(
    getWeeklyStats: GetWeeklyStatsUseCase
) : ViewModel() {

    private val selectedMetric = MutableStateFlow(Metric.STEPS)

    val state: StateFlow<StatisticsState> =
        combine(getWeeklyStats(), selectedMetric) { weekly, metric ->
            StatisticsState(isLoading = false, weekly = weekly, selectedMetric = metric)
        }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), StatisticsState())

    fun onMetricSelected(metric: Metric) {
        selectedMetric.value = metric
    }
}