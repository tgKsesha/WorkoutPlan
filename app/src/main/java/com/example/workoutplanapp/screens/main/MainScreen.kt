package com.example.workoutplanapp.screens.main

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.workoutplanapp.navigation.Screens
import com.example.workoutplanapp.network.ApiService
import com.example.workoutplanapp.network.models.WorkoutDto

@Composable
fun MainScreen(navController: NavController) {

    val workouts = remember { mutableStateListOf<WorkoutDto>() }
    var message by remember { mutableStateOf("") }

    //  каждый раз когда экран становится активным — список перезагружается
    LaunchedEffect(navController.currentBackStackEntry) {
        try {
            workouts.clear()
            val list = ApiService.getWorkouts()
            workouts.addAll(list)
        } catch (e: Exception) {
            message = "Ошибка загрузки"
            e.printStackTrace()
        }
    }

    Column(
        Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {

        Row(
            Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text("Список тренировок", style = MaterialTheme.typography.titleLarge)

            Button(onClick = {
                navController.navigate(Screens.CREATE_WORKOUT)
            }) {
                Text("Добавить")
            }
        }

        Spacer(Modifier.height(16.dp))

        LazyColumn(modifier = Modifier.fillMaxSize()) {
            items(workouts) { w ->
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 4.dp)
                ) {
                    Column(Modifier.padding(12.dp)) {
                        Text(w.title, style = MaterialTheme.typography.titleMedium)
                        Spacer(Modifier.height(4.dp))
                        Text(w.description)
                    }
                }
            }
        }

        if (message.isNotEmpty()) {
            Spacer(Modifier.height(16.dp))
            Text(message, color = MaterialTheme.colorScheme.error)
        }
    }
}
