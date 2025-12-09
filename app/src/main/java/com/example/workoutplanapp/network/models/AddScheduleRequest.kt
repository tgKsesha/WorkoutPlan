package com.example.workoutplanapp.network.models

import kotlinx.serialization.Serializable
@Serializable
data class AddScheduleRequest(
    val userId: Int,
    val workoutId: Int,
    val time: String
)
