package com.example.workoutplanapp.network.models

import kotlinx.serialization.Serializable

@Serializable
data class CreateWorkoutRequest(
    val title: String,
    val description: String,
    val trainerId: Int
)
