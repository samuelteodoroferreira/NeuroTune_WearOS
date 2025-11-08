package com.neurotune.shared.models

import kotlinx.serialization.Serializable

@Serializable
data class HealthData(
    val heartRate: Int = 0,
    val steps: Int = 0,
    val timestamp: Long = System.currentTimeMillis(),
    val stressLevel: StressLevel = StressLevel.NORMAL
)

@Serializable
enum class StressLevel {
    LOW,
    NORMAL,
    MODERATE,
    HIGH,
    CRITICAL
}

@Serializable
data class WeatherData(
    val temperature: Double,
    val description: String,
    val humidity: Int,
    val city: String
)

@Serializable
data class MotivationQuote(
    val text: String,
    val author: String? = null
)

@Serializable
data class ChatMessage(
    val id: String,
    val text: String,
    val sender: String, // "wear" or "mobile"
    val timestamp: Long = System.currentTimeMillis()
)

@Serializable
data class BreathingSession(
    val duration: Int, // em segundos
    val initialHeartRate: Int,
    val finalHeartRate: Int,
    val stressReduction: Float // porcentagem de redução
)


