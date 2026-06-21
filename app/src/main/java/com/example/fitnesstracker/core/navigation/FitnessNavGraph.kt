package com.example.fitnesstracker.core.navigation

import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.BarChart
import androidx.compose.material.icons.filled.Flag
import androidx.compose.material.icons.filled.History
import androidx.compose.material.icons.filled.Home
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.fitnesstracker.presentation.dashboard.DashboardScreen
import com.example.fitnesstracker.presentation.goals.GoalsScreen
import com.example.fitnesstracker.presentation.history.HistoryScreen
import com.example.fitnesstracker.presentation.statistics.StatisticsScreen
import com.example.fitnesstracker.presentation.workouts.WorkoutFormScreen

private data class TabItem(
    val destination: Destination,
    val label: String,
    val icon: ImageVector
)

private val bottomTabs = listOf(
    TabItem(Destination.Dashboard, "Home", Icons.Default.Home),
    TabItem(Destination.History, "History", Icons.Default.History),
    TabItem(Destination.Statistics, "Stats", Icons.Default.BarChart),
    TabItem(Destination.Goals, "Goals", Icons.Default.Flag),
)

@Composable
fun FitnessNavGraph(navController: NavHostController = rememberNavController()) {
    val backStackEntry by navController.currentBackStackEntryAsState()
    val currentDestination = backStackEntry?.destination
    val showBottomBar = bottomTabs.any { it.destination.route == currentDestination?.route }

    Scaffold(
        bottomBar = {
            if (showBottomBar) {
                NavigationBar {
                    bottomTabs.forEach { tab ->
                        val selected = currentDestination?.hierarchy?.any {
                            it.route == tab.destination.route
                        } == true
                        NavigationBarItem(
                            selected = selected,
                            onClick = {
                                navController.navigate(tab.destination.route) {
                                    // Keep each tab's state; avoid stacking duplicates.
                                    popUpTo(navController.graph.findStartDestination().id) {
                                        saveState = true
                                    }
                                    launchSingleTop = true
                                    restoreState = true
                                }
                            },
                            icon = { Icon(tab.icon, contentDescription = tab.label) },
                            label = { Text(tab.label) }
                        )
                    }
                }
            }
        }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = Destination.Dashboard.route,
            modifier = Modifier.padding(innerPadding)
        ) {
            composable(Destination.Dashboard.route) {
                DashboardScreen(
                    onAddWorkout = { navController.navigate(Destination.WorkoutForm.addRoute()) }
                )
            }
            composable(Destination.History.route) {
                HistoryScreen(
                    onEditWorkout = { id ->
                        navController.navigate(Destination.WorkoutForm.editRoute(id))
                    }
                )
            }
            composable(Destination.Statistics.route) { StatisticsScreen() }
            composable(Destination.Goals.route) { GoalsScreen() }

            composable(
                route = Destination.WorkoutForm.route,
                arguments = listOf(
                    navArgument(Destination.WorkoutForm.ARG_WORKOUT_ID) {
                        type = NavType.LongType
                        defaultValue = -1L
                    }
                )
            ) {
                WorkoutFormScreen(
                    onNavigateBack = { navController.popBackStack() }
                )
            }
        }
    }
}