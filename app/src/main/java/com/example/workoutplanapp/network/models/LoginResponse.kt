package com.example.workoutplanapp.network.models

import kotlinx.serialization.Serializable
@Serializable
data class LoginResponse(
    val username: String,
    val role: String
)
