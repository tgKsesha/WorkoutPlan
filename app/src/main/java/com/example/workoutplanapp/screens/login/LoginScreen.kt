package com.example.workoutplanapp.screens.login

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.workoutplanapp.navigation.Screens
import com.example.workoutplanapp.network.ApiService
import com.example.workoutplanapp.network.models.LoginRequest
import kotlinx.coroutines.launch

@Composable
fun LoginScreen(navController: NavController) {

    var username by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var message by remember { mutableStateOf("") }

    val scope = rememberCoroutineScope()

    Column(
        Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Text("Вход", style = MaterialTheme.typography.titleLarge)

        Spacer(Modifier.height(16.dp))

        OutlinedTextField(
            value = username,
            onValueChange = { username = it },
            label = { Text("Логин") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(Modifier.height(8.dp))

        OutlinedTextField(
            value = password,
            onValueChange = { password = it },
            label = { Text("Пароль") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(Modifier.height(16.dp))

        Button(
            onClick = {
                scope.launch {
                    val response = ApiService.login(LoginRequest(username, password))

                    if (response != null) {
                        message = if (response.role == "trainer") {
                            "Вы вошли как ТРЕНЕР"
                        } else {
                            "Успешный вход"
                        }

                        // Переход на главный экран
                        navController.navigate(Screens.MAIN)
                    } else {
                        message = "Неверный логин или пароль"
                    }
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Войти")
        }

        Spacer(Modifier.height(16.dp))

        // Кнопка перехода к регистрации
        Button(
            onClick = { navController.navigate(Screens.REGISTER) },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Регистрация")
        }

        Spacer(Modifier.height(16.dp))
        Text(message)
    }
}
