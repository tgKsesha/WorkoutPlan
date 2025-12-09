package com.example.workoutplanapp.network.models

import kotlinx.serialization.Serializable
@Serializable
data class ScheduleItemDto(
    val id: Int,
    val workoutId: Int,
    val time: String
)
