package com.example.workoutplanapp.network.models

import kotlinx.serialization.Serializable
@Serializable
data class WorkoutDto(
    val id: Int,
    val title: String,
    val description: String,
    val trainerId: Int
)
