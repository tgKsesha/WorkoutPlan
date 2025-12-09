package com.example.workoutplanapp.screens.create

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import com.example.workoutplanapp.network.ApiService
import com.example.workoutplanapp.network.models.CreateWorkoutRequest
import kotlinx.coroutines.launch

@Composable
fun CreateWorkoutScreen(navController: NavHostController, userId: Int) {

    var title by remember { mutableStateOf("") }
    var description by remember { mutableStateOf("") }
    var message by remember { mutableStateOf("") }

    val scope = rememberCoroutineScope()

    Column(
        Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {

        Text("Создать тренировку", style = MaterialTheme.typography.titleLarge)
        Spacer(Modifier.height(16.dp))

        OutlinedTextField(
            value = title,
            onValueChange = { title = it },
            label = { Text("Название") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(Modifier.height(8.dp))

        OutlinedTextField(
            value = description,
            onValueChange = { description = it },
            label = { Text("Описание") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(Modifier.height(16.dp))

        Button(
            modifier = Modifier.fillMaxWidth(),
            onClick = {
                scope.launch {
                    val ok = ApiService.createWorkout(
                        CreateWorkoutRequest(
                            title = title,
                            description = description,
                            trainerId = userId
                        )
                    )

                    if (ok) {
                        message = "Тренировка создана!"
                        navController.popBackStack() // вернуться назад
                    } else {
                        message = "Ошибка создания"
                    }
                }
            }
        ) {
            Text("Создать тренировку")
        }

        Spacer(Modifier.height(12.dp))
        Text(message)
    }
}
