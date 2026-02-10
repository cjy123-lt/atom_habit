package com.example.atom_habit.ui.navigation

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.atom_habit.R
import com.example.atom_habit.ui.screen.HabitCreateScreen
import com.example.atom_habit.ui.screen.HabitDetailScreen
import com.example.atom_habit.ui.screen.HabitEditScreen
import com.example.atom_habit.ui.screen.HabitListScreen
import com.example.atom_habit.ui.screen.PomodoroScreen
import com.example.atom_habit.ui.screen.StatisticsScreen
import com.example.atom_habit.ui.screen.SettingsScreen

data class BottomNavItem(
    val route: String,
    val labelRes: Int,
    val iconRes: Int
)

private val bottomNavItems = listOf(
    BottomNavItem(Routes.HABIT_LIST, R.string.nav_habits, R.drawable.ic_nav_habit),
    BottomNavItem(Routes.STATISTICS, R.string.nav_statistics, R.drawable.ic_nav_statistics),
    BottomNavItem(Routes.POMODORO, R.string.nav_pomodoro, R.drawable.ic_nav_pomodoro),
    BottomNavItem(Routes.SETTINGS, R.string.nav_settings, R.drawable.ic_nav_settings)
)

private val showBottomBarRoutes = setOf(
    Routes.HABIT_LIST,
    Routes.STATISTICS,
    Routes.POMODORO,
    Routes.SETTINGS
)

@Composable
fun AppNavGraph() {
    val navController = rememberNavController()
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route
    val showBottomBar = currentRoute in showBottomBarRoutes

    Scaffold(
        bottomBar = {
            if (showBottomBar) {
                NavigationBar {
                    bottomNavItems.forEach { item ->
                        NavigationBarItem(
                            icon = { Icon(painterResource(item.iconRes), contentDescription = null) },
                            label = { Text(stringResource(item.labelRes)) },
                            selected = navBackStackEntry?.destination?.hierarchy?.any { it.route == item.route } == true,
                            onClick = {
                                navController.navigate(item.route) {
                                    popUpTo(navController.graph.findStartDestination().id) { saveState = true }
                                    launchSingleTop = true
                                    restoreState = true
                                }
                            },
                            colors = NavigationBarItemDefaults.colors()
                        )
                    }
                }
            }
        }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = Routes.HABIT_LIST,
            modifier = Modifier.padding(innerPadding)
        ) {
            composable(Routes.HABIT_LIST) { HabitListScreen() }
            composable(Routes.STATISTICS) { StatisticsScreen() }
            composable(Routes.POMODORO) { PomodoroScreen() }
            composable(Routes.SETTINGS) { SettingsScreen() }
            composable(
                route = Routes.HABIT_DETAIL,
                arguments = listOf(navArgument("habitId") { type = NavType.LongType })
            ) { backStackEntry ->
                val habitId = backStackEntry.arguments?.getLong("habitId") ?: 0L
                HabitDetailScreen(habitId = habitId)
            }
            composable(Routes.HABIT_CREATE) { HabitCreateScreen() }
            composable(
                route = Routes.HABIT_EDIT,
                arguments = listOf(navArgument("habitId") { type = NavType.LongType })
            ) { backStackEntry ->
                val habitId = backStackEntry.arguments?.getLong("habitId") ?: 0L
                HabitEditScreen(habitId = habitId)
            }
        }
    }
}
