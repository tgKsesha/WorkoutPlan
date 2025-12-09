package com.example.workoutplanapp.network


import io.ktor.client.*
import io.ktor.client.engine.okhttp.*
import io.ktor.client.plugins.contentnegotiation.*
import io.ktor.serialization.kotlinx.json.*

object ApiClient {
    val client = HttpClient(OkHttp) {
        install(ContentNegotiation) {
            json()
        }
    }

    const val BASE_URL = "http://10.0.2.2:8080" // для эмулятора Android
}
