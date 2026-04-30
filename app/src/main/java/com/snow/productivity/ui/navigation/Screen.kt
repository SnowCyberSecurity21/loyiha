package com.snow.productivity.ui.navigation

sealed class Screen(val route: String) {
    object Splash    : Screen("splash")
    object Dashboard : Screen("dashboard")
    object Notes     : Screen("notes")
    object Tasks     : Screen("tasks")
    object AddNote   : Screen("add_note")
    object AddTask   : Screen("add_task")
}
