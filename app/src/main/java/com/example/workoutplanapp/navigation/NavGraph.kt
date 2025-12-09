package com.example.workoutplanapp.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.workoutplanapp.screens.login.LoginScreen
import com.example.workoutplanapp.screens.register.RegisterScreen
import com.example.workoutplanapp.screens.main.MainScreen
import com.example.workoutplanapp.screens.create.CreateWorkoutScreen

object Screens {
    const val LOGIN = "login"
    const val REGISTER = "register"
    const val MAIN = "main"
    const val CREATE_WORKOUT = "create_workout"
}

@Composable
fun AppNavGraph(navController: NavHostController) {
    NavHost(
        navController = navController,
        startDestination = Screens.LOGIN
    ) {

        composable(Screens.LOGIN) {
            LoginScreen(navController)
        }

        composable(Screens.REGISTER) {
            RegisterScreen(navController)
        }

        composable(Screens.MAIN) {
            MainScreen(navController)
        }

        // Экран создания тренировки
        composable(Screens.CREATE_WORKOUT) {
            // Пока userId = 1 — позже заменим на реальный ID
            CreateWorkoutScreen(navController, userId = 1)
        }
    }
}
