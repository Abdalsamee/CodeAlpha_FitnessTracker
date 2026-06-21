package com.example.fitnesstracker.presentation.dashboard

import android.Manifest
import android.content.Intent
import android.content.pm.PackageManager
import android.net.Uri
import android.os.Build
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.DirectionsWalk
import androidx.compose.material.icons.filled.FitnessCenter
import androidx.compose.material.icons.filled.LocalFireDepartment
import androidx.compose.material.icons.filled.Timer
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExtendedFloatingActionButton
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontVariation.Settings
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.core.content.ContextCompat
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.fitnesstracker.core.ui.components.GoalProgressBar
import com.example.fitnesstracker.core.ui.components.SectionHeader
import com.example.fitnesstracker.core.ui.components.StatCard
import java.time.LocalDate
import java.time.LocalTime
import java.time.format.DateTimeFormatter

private val CalorieColor = Color(0xFFFF4D4D)  // red
private val MinutesColor = Color(0xFF36C5F0)  // cyan
private val WorkoutColor = Color(0xFFFFB020)  // amber

@Composable
fun DashboardScreen(
    onAddWorkout: () -> Unit = {},
    viewModel: DashboardViewModel = hiltViewModel()
) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    val context = LocalContext.current
    var deniedOnce by rememberSaveable { mutableStateOf(false) }

    val permissionLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) { granted ->
        viewModel.onPermissionResult(granted)
        if (!granted) deniedOnce = true
    }

    LaunchedEffect(Unit) {
        if (Build.VERSION.SDK_INT < Build.VERSION_CODES.Q) {
            viewModel.onPermissionResult(true)
        } else {
            val granted = ContextCompat.checkSelfPermission(
                context, Manifest.permission.ACTIVITY_RECOGNITION
            ) == PackageManager.PERMISSION_GRANTED
            if (granted) viewModel.onPermissionResult(true)
        }
    }

    DashboardContent(
        state = state,
        deniedOnce = deniedOnce,
        onRequestPermission = { permissionLauncher.launch(Manifest.permission.ACTIVITY_RECOGNITION) },
        onOpenSettings = {
            val intent = Intent(
                android.provider.Settings.ACTION_APPLICATION_DETAILS_SETTINGS,
                Uri.fromParts("package", context.packageName, null)
            )
            context.startActivity(intent)
        },
        onAddWorkout = onAddWorkout
    )
}

@Composable
private fun DashboardContent(
    state: DashboardState,
    deniedOnce: Boolean,
    onRequestPermission: () -> Unit,
    onOpenSettings: () -> Unit,
    onAddWorkout: () -> Unit
) {


    Scaffold(
        floatingActionButton = {
            ExtendedFloatingActionButton(
                onClick = onAddWorkout,
                icon = { Icon(Icons.Default.Add, contentDescription = null) },
                text = { Text("Log workout") }
            )
        }
    ) { padding ->
        Column(
            Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(padding)
                .padding(horizontal = 20.dp)
        ) {
            Spacer(Modifier.height(8.dp))
            GreetingHeader()
            Spacer(Modifier.height(20.dp))

            if (!state.hasActivityPermission) {
                PermissionCard(
                    deniedOnce = deniedOnce,
                    onRequest = onRequestPermission,
                    onOpenSettings = onOpenSettings
                )
                Spacer(Modifier.height(20.dp))
            }
            Card(
                Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(28.dp),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.surfaceContainer
                )
            ) {
                Column(
                    Modifier.fillMaxWidth().padding(24.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    StepRing(state.stepProgress, state.steps, state.goals.stepGoal)
                    Spacer(Modifier.height(8.dp))
                    val remaining = (state.goals.stepGoal - state.steps).coerceAtLeast(0)
                    Text(
                        if (remaining == 0) "Step goal reached \uD83C\uDF89"
                        else "%,d steps to go".format(remaining),
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.primary,
                        fontWeight = FontWeight.Medium
                    )
                }
            }

            Spacer(Modifier.height(24.dp))
            SectionHeader("Today")
            Spacer(Modifier.height(12.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                StatCard(Icons.Default.LocalFireDepartment, "Calories", "${state.totalCalories}", CalorieColor, Modifier.weight(1f))
                StatCard(Icons.Default.Timer, "Minutes", "${state.totalDurationMinutes}", MinutesColor, Modifier.weight(1f))
                StatCard(Icons.Default.FitnessCenter, "Workouts", "${state.workoutCount}", WorkoutColor, Modifier.weight(1f))
            }

            Spacer(Modifier.height(24.dp))
            SectionHeader("Goal progress")
            Spacer(Modifier.height(12.dp))
            GoalProgressBar("Calories", state.totalCalories, state.goals.calorieGoal, state.calorieProgress, CalorieColor, Modifier.fillMaxWidth())
            Spacer(Modifier.height(16.dp))
            GoalProgressBar("Active minutes", state.totalDurationMinutes, state.goals.workoutMinutesGoal, state.durationProgress, MinutesColor, Modifier.fillMaxWidth())

            Spacer(Modifier.height(100.dp)) // clearance for the FAB
        }
    }
}

@Composable
private fun GreetingHeader() {
    val greeting = remember {
        when (LocalTime.now().hour) {
            in 5..11 -> "Good morning"
            in 12..16 -> "Good afternoon"
            in 17..21 -> "Good evening"
            else -> "Good night"
        }
    }
    val date = remember { LocalDate.now().format(DateTimeFormatter.ofPattern("EEEE, MMM d")) }
    Column {
        Text(greeting, style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.Bold)
        Text(date, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
    }
}

@Composable
private fun PermissionCard(
    deniedOnce: Boolean,
    onRequest: () -> Unit,
    onOpenSettings: () -> Unit
) {
    Card(
        Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.secondaryContainer
        )
    ) {
        Row(Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
            Icon(
                Icons.Default.DirectionsWalk, contentDescription = null,
                tint = MaterialTheme.colorScheme.onSecondaryContainer
            )
            Spacer(Modifier.width(12.dp))
            Column(Modifier.weight(1f)) {
                Text(
                    "Track your steps",
                    style = MaterialTheme.typography.titleSmall,
                    color = MaterialTheme.colorScheme.onSecondaryContainer
                )
                Text(
                    if (deniedOnce) "Enable activity access in Settings to count steps."
                    else "Allow activity access to count steps automatically.",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSecondaryContainer
                )
            }
            Spacer(Modifier.width(8.dp))
            FilledTonalButton(onClick = if (deniedOnce) onOpenSettings else onRequest) {
                Text(if (deniedOnce) "Settings" else "Allow")
            }
        }
    }
}