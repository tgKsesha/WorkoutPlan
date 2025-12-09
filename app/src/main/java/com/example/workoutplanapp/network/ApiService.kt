package com.example.workoutplanapp.network

import com.example.workoutplanapp.network.models.*
import io.ktor.client.call.*
import io.ktor.client.request.*
import io.ktor.http.*

object ApiService {

    suspend fun register(req: RegisterRequest): Boolean {
        val response = ApiClient.client.post("${ApiClient.BASE_URL}/register") {
            contentType(ContentType.Application.Json)
            setBody(req)
        }
        return response.status == HttpStatusCode.Created
    }

    suspend fun login(req: LoginRequest): LoginResponse? {
        val response = ApiClient.client.post("${ApiClient.BASE_URL}/login") {
            contentType(ContentType.Application.Json)
            setBody(req)
        }
        return if (response.status == HttpStatusCode.OK) response.body() else null
    }

    suspend fun getWorkouts(): List<WorkoutDto> {
        return ApiClient.client.get("${ApiClient.BASE_URL}/workouts").body()
    }

    suspend fun getSchedule(userId: Int): List<ScheduleItemDto> {
        return ApiClient.client.get("${ApiClient.BASE_URL}/schedule/$userId").body()
    }

    suspend fun addSchedule(req: AddScheduleRequest): Boolean {
        val response = ApiClient.client.post("${ApiClient.BASE_URL}/schedule/add") {
            contentType(ContentType.Application.Json)
            setBody(req)
        }
        return response.status == HttpStatusCode.Created
    }

    suspend fun createWorkout(req: CreateWorkoutRequest): Boolean {
        val response = ApiClient.client.post("${ApiClient.BASE_URL}/workouts") {
            contentType(ContentType.Application.Json)
            setBody(req)
        }
        return response.status == HttpStatusCode.Created
    }

}
