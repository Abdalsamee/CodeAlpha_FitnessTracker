package com.example.fitnesstracker.presentation.statistics

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.DirectionsWalk
import androidx.compose.material.icons.filled.LocalFireDepartment
import androidx.compose.material.icons.filled.Timer
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.SegmentedButton
import androidx.compose.material3.SegmentedButtonDefaults
import androidx.compose.material3.SingleChoiceSegmentedButtonRow
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.fitnesstracker.core.ui.components.StatCard
import com.example.fitnesstracker.domain.model.WeeklyStats

private val StepsColor = Color(0xFFFF5A1F)
private val CaloriesColor = Color(0xFFFF4D4D)
private val MinutesColor = Color(0xFF36C5F0)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun StatisticsScreen(
    viewModel: StatisticsViewModel = hiltViewModel()
) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    val metric = state.selectedMetric
    val accent = metric.color()
    val values = state.weekly.values(metric)

    Column(
        Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 20.dp)
    ) {
        Spacer(Modifier.height(12.dp))
        Text("Statistics", style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.Bold)
        Text("Last 7 days", style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)

        Spacer(Modifier.height(20.dp))
        Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            StatCard(Icons.Default.DirectionsWalk, "Steps", "%,d".format(state.weekly.totalSteps), StepsColor, Modifier.weight(1f))
            StatCard(Icons.Default.LocalFireDepartment, "Calories", "${state.weekly.totalCalories}", CaloriesColor, Modifier.weight(1f))
            StatCard(Icons.Default.Timer, "Minutes", "${state.weekly.totalMinutes}", MinutesColor, Modifier.weight(1f))
        }

        Spacer(Modifier.height(24.dp))
        SingleChoiceSegmentedButtonRow(Modifier.fillMaxWidth()) {
            Metric.entries.forEachIndexed { index, m ->
                SegmentedButton(
                    selected = metric == m,
                    onClick = { viewModel.onMetricSelected(m) },
                    shape = SegmentedButtonDefaults.itemShape(index, Metric.entries.size)
                ) {
                    Text(m.label())
                }
            }
        }

        Spacer(Modifier.height(20.dp))
        if (state.weekly.days.isNotEmpty()) {
            Surface(
                color = MaterialTheme.colorScheme.surfaceContainer,
                shape = RoundedCornerShape(24.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(Modifier.padding(20.dp)) {
                    WeeklyChart(
                        days = state.weekly.days,
                        values = values,
                        accent = accent,
                        unit = metric.unit()
                    )
                }
            }
        }

        Spacer(Modifier.height(40.dp))
    }
}

private fun Metric.label(): String = when (this) {
    Metric.STEPS -> "Steps"
    Metric.CALORIES -> "Calories"
    Metric.MINUTES -> "Minutes"
}

private fun Metric.unit(): String = when (this) {
    Metric.STEPS -> "steps"
    Metric.CALORIES -> "cal"
    Metric.MINUTES -> "min"
}

private fun Metric.color(): Color = when (this) {
    Metric.STEPS -> StepsColor
    Metric.CALORIES -> CaloriesColor
    Metric.MINUTES -> MinutesColor
}

private fun WeeklyStats.values(metric: Metric): List<Int> = days.map {
    when (metric) {
        Metric.STEPS -> it.steps
        Metric.CALORIES -> it.calories
        Metric.MINUTES -> it.minutes
    }
}