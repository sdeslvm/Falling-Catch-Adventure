package com.example.catchfalling.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.catchfalling.ui.screen.MenuScreen
import com.example.catchfalling.ui.screen.GameScreen
import com.example.catchfalling.ui.screen.SettingsScreen
import com.example.catchfalling.ui.screen.AchievementsScreen
import com.example.catchfalling.ui.screen.WinScreen
import com.example.catchfalling.ui.screen.GameOverScreen
import com.example.catchfalling.viewmodel.GameViewModel
import com.example.catchfalling.viewmodel.SettingsViewModel
import com.example.catchfalling.viewmodel.AchievementViewModel

sealed class Screen(val route: String) {
    object Menu : Screen("menu")
    object Game : Screen("game")
    object Settings : Screen("settings")
    object Achievements : Screen("achievements")
    object Win : Screen("win")
    object GameOver : Screen("gameover")
}

@Composable
fun AppNavGraph(navController: NavHostController) {
    val gameViewModel: GameViewModel = viewModel()
    val settingsViewModel: SettingsViewModel = viewModel()
    val achievementViewModel: AchievementViewModel = viewModel()

    NavHost(navController = navController, startDestination = Screen.Menu.route) {
        composable(Screen.Menu.route) {
            MenuScreen(
                onPlayClick = {
                    gameViewModel.startGame()
                    navController.navigate(Screen.Game.route)
                },
                onSettingsClick = {
                    navController.navigate(Screen.Settings.route)
                },
                onAchievementsClick = {
                    navController.navigate(Screen.Achievements.route)
                }
            )
        }

        composable(Screen.Game.route) {
            GameScreen(
                viewModel = gameViewModel,
                onGameOver = {
                    navController.navigate(Screen.GameOver.route) {
                        popUpTo(Screen.Game.route) { inclusive = true }
                    }
                },
                onMenuClick = {
                    navController.navigate(Screen.Menu.route) {
                        popUpTo(Screen.Game.route) { inclusive = true }
                    }
                }
            )
        }

        composable(Screen.Settings.route) {
            SettingsScreen(
                viewModel = settingsViewModel,
                onBackClick = {
                    navController.popBackStack()
                }
            )
        }

        composable(Screen.Achievements.route) {
            AchievementsScreen(
                viewModel = achievementViewModel,
                onBackClick = {
                    navController.popBackStack()
                }
            )
        }

        composable(Screen.Win.route) {
            WinScreen(
                score = gameViewModel.gameState.value.score,
                coins = gameViewModel.gameState.value.coins,
                onContinueClick = {
                    gameViewModel.resetGame()
                    navController.navigate(Screen.Game.route) {
                        popUpTo(Screen.Win.route) { inclusive = true }
                    }
                },
                onMenuClick = {
                    gameViewModel.resetGame()
                    navController.navigate(Screen.Menu.route) {
                        popUpTo(Screen.Win.route) { inclusive = true }
                    }
                }
            )
        }

        composable(Screen.GameOver.route) {
            GameOverScreen(
                score = gameViewModel.gameState.value.score,
                coins = gameViewModel.gameState.value.coins,
                onRestartClick = {
                    gameViewModel.resetGame()
                    gameViewModel.startGame()
                    navController.navigate(Screen.Game.route) {
                        popUpTo(Screen.GameOver.route) { inclusive = true }
                    }
                },
                onMenuClick = {
                    gameViewModel.resetGame()
                    navController.navigate(Screen.Menu.route) {
                        popUpTo(Screen.GameOver.route) { inclusive = true }
                    }
                }
            )
        }
    }
}
