package com.snow.productivity.ui.navigation

import androidx.compose.animation.EnterTransition
import androidx.compose.animation.ExitTransition
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Dashboard
import androidx.compose.material.icons.filled.List
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.snow.productivity.ui.screens.*
import com.snow.productivity.viewmodel.ProductivityViewModel

// Only these routes show the bottom bar
private val bottomBarRoutes = setOf(Screen.Dashboard.route, Screen.Tasks.route)

@Composable
fun AppNavGraph(viewModel: ProductivityViewModel) {
    val navController = rememberNavController()

    Scaffold(
        containerColor = Color(0xFF010409),
        bottomBar = {
            val navBackStackEntry by navController.currentBackStackEntryAsState()
            val currentRoute = navBackStackEntry?.destination?.route

            if (currentRoute in bottomBarRoutes) {
                NavigationBar(
                    containerColor = Color(0xFF0D1117),
                    contentColor = MaterialTheme.colorScheme.primary
                ) {
                    val currentDestination = navBackStackEntry?.destination

                    NavigationBarItem(
                        icon = { Icon(Icons.Default.Dashboard, contentDescription = null) },
                        label = { Text("Bosh sahifa") },
                        selected = currentDestination?.hierarchy
                            ?.any { it.route == Screen.Dashboard.route } == true,
                        onClick = {
                            navController.navigate(Screen.Dashboard.route) {
                                popUpTo(Screen.Dashboard.route) {
                                    saveState = true
                                    inclusive = false
                                }
                                launchSingleTop = true
                                restoreState = true
                            }
                        }
                    )

                    NavigationBarItem(
                        icon = { Icon(Icons.Default.List, contentDescription = null) },
                        label = { Text("Vazifalar") },
                        selected = currentDestination?.hierarchy
                            ?.any { it.route == Screen.Tasks.route } == true,
                        onClick = {
                            navController.navigate(Screen.Tasks.route) {
                                popUpTo(Screen.Dashboard.route) {
                                    saveState = true
                                    inclusive = false
                                }
                                launchSingleTop = true
                                restoreState = true
                            }
                        }
                    )
                }
            }
        }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = Screen.Splash.route,
            modifier = Modifier.padding(innerPadding),
            enterTransition = {
                slideInHorizontally(
                    initialOffsetX = { it },
                    animationSpec = tween(280)
                ) + fadeIn(animationSpec = tween(280))
            },
            exitTransition = {
                slideOutHorizontally(
                    targetOffsetX = { -it / 3 },
                    animationSpec = tween(280)
                ) + fadeOut(animationSpec = tween(180))
            },
            popEnterTransition = {
                slideInHorizontally(
                    initialOffsetX = { -it / 3 },
                    animationSpec = tween(280)
                ) + fadeIn(animationSpec = tween(280))
            },
            popExitTransition = {
                slideOutHorizontally(
                    targetOffsetX = { it },
                    animationSpec = tween(280)
                ) + fadeOut(animationSpec = tween(180))
            }
        ) {

            composable(
                route = Screen.Splash.route,
                enterTransition = { EnterTransition.None },
                exitTransition  = { fadeOut(animationSpec = tween(400)) },
                popEnterTransition = { EnterTransition.None },
                popExitTransition  = { ExitTransition.None }
            ) {
                SplashScreen(
                    onFinished = {
                        navController.navigate(Screen.Dashboard.route) {
                            popUpTo(Screen.Splash.route) { inclusive = true }
                        }
                    }
                )
            }

            composable(
                route = Screen.Dashboard.route,
                enterTransition    = { fadeIn(animationSpec = tween(250)) },
                exitTransition     = { fadeOut(animationSpec = tween(200)) },
                popEnterTransition = { fadeIn(animationSpec = tween(250)) },
                popExitTransition  = { fadeOut(animationSpec = tween(200)) }
            ) {
                DashboardScreen(
                    onNavigate = { route -> 
                        navController.navigate(route) {
                            launchSingleTop = true
                        } 
                    },
                    viewModel = viewModel
                )
            }

            composable(route = Screen.Notes.route) {
                NotesScreen(
                    onBack = { navController.popBackStack() },
                    viewModel = viewModel
                )
            }

            composable(
                route = Screen.Tasks.route,
                enterTransition    = { fadeIn(animationSpec = tween(250)) },
                exitTransition     = { fadeOut(animationSpec = tween(200)) },
                popEnterTransition = { fadeIn(animationSpec = tween(250)) },
                popExitTransition  = { fadeOut(animationSpec = tween(200)) }
            ) {
                TasksScreen(
                    onNavigate = { route -> 
                        navController.navigate(route) {
                            launchSingleTop = true
                        }
                    },
                    onBack = { navController.popBackStack() },
                    viewModel = viewModel
                )
            }

            composable(route = Screen.AddNote.route) {
                AddNoteScreen(
                    onBack = { navController.popBackStack() },
                    viewModel = viewModel
                )
            }

            composable(route = Screen.AddTask.route) {
                AddTaskScreen(
                    onBack = { navController.popBackStack() },
                    viewModel = viewModel
                )
            }
        }
    }
}
