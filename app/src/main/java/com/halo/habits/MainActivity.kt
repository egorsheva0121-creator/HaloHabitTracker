package com.halo.habits

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import androidx.wear.compose.navigation.SwipeDismissableNavHost
import androidx.wear.compose.navigation.composable
import androidx.wear.compose.navigation.rememberSwipeDismissableNavController
import com.halo.habits.ui.screens.EditHabitScreen
import com.halo.habits.ui.screens.HabitListScreen
import com.halo.habits.ui.screens.StatsScreen
import com.halo.habits.ui.theme.HaloTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        installSplashScreen()
        super.onCreate(savedInstanceState)
        setContent {
            HaloTheme {
                val nav = rememberSwipeDismissableNavController()
                SwipeDismissableNavHost(
                    navController = nav,
                    startDestination = "list",
                ) {
                    composable("list") {
                        HabitListScreen(
                            onAdd = { nav.navigate("edit/0") },
                            onEdit = { id -> nav.navigate("edit/$id") },
                            onStats = { nav.navigate("stats") },
                        )
                    }
                    composable("edit/{id}") { entry ->
                        val id = entry.arguments?.getString("id")?.toLongOrNull() ?: 0L
                        EditHabitScreen(
                            habitId = id,
                            onDone = { nav.popBackStack() },
                        )
                    }
                    composable("stats") {
                        StatsScreen(onBack = { nav.popBackStack() })
                    }
                }
            }
        }
    }
}
