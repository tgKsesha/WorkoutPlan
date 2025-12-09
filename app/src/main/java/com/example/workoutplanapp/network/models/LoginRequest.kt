package com.example.workoutplanapp.network.models

import kotlinx.serialization.Serializable
@Serializable
data class LoginRequest(
    val username: String,
    val password: String
)
