package com.neurotune.shared

object Constants {
    // Data Layer paths
    const val PATH_HEALTH_DATA = "/health_data"
    const val PATH_CHAT_MESSAGE = "/chat_message"
    const val PATH_WEATHER = "/weather"
    const val PATH_MOTIVATION = "/motivation"
    const val PATH_BREATHING_SESSION = "/breathing_session"
    
    // Capabilities
    const val CAPABILITY_WEAR = "wear_app"
    const val CAPABILITY_MOBILE = "mobile_app"
    
    // Sensor update intervals
    const val HEART_RATE_UPDATE_INTERVAL_MS = 5000L
    const val STEPS_UPDATE_INTERVAL_MS = 10000L
    
    // Stress detection thresholds
    const val HIGH_STRESS_HR_THRESHOLD = 100
    const val MODERATE_STRESS_HR_THRESHOLD = 85
    const val LOW_STRESS_HR_THRESHOLD = 60
}


