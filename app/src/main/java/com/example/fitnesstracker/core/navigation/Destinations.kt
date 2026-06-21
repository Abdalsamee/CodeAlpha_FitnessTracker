package com.example.fitnesstracker.core.navigation

sealed class Destination(val route: String) {
    data object Dashboard : Destination("dashboard")
    data object History : Destination("history")
    data object Statistics : Destination("statistics")
    data object Goals : Destination("goals")

    // One route, two modes: no id = add, real id = edit.
    data object WorkoutForm : Destination("workout_form?workoutId={workoutId}") {
        const val ARG_WORKOUT_ID = "workoutId"
        fun addRoute() = "workout_form"
        fun editRoute(id: Long) = "workout_form?workoutId=$id"
    }
}