package com.neurotune.wear.data.datalayer

import android.content.Context
import com.google.android.gms.wearable.CapabilityClient
import com.google.android.gms.wearable.DataClient
import com.google.android.gms.wearable.DataMap
import com.google.android.gms.wearable.PutDataMapRequest
import com.google.android.gms.wearable.Wearable
import com.neurotune.shared.Constants
import com.neurotune.shared.models.ChatMessage
import com.neurotune.shared.models.HealthData
import com.neurotune.shared.models.WeatherData
import com.neurotune.shared.models.MotivationQuote
import kotlinx.coroutines.tasks.await
import kotlinx.serialization.encodeToString
import kotlinx.serialization.json.Json

class DataLayerService(private val context: Context) {
    private val dataClient: DataClient = Wearable.getDataClient(context)
    private val capabilityClient: CapabilityClient = Wearable.getCapabilityClient(context)
    private val json = Json { ignoreUnknownKeys = true }
    
    suspend fun sendHealthData(healthData: HealthData) {
        try {
            val putDataMapRequest = PutDataMapRequest.create(Constants.PATH_HEALTH_DATA)
            putDataMapRequest.dataMap.putString("data", json.encodeToString(healthData))
            putDataMapRequest.dataMap.putLong("timestamp", System.currentTimeMillis())
            
            val putDataRequest = putDataMapRequest.asPutDataRequest()
            putDataRequest.setUrgent()
            
            dataClient.putDataItem(putDataRequest).await()
        } catch (e: Exception) {
            // Handle error
        }
    }
    
    suspend fun sendChatMessage(message: String) {
        try {
            val chatMessage = ChatMessage(
                id = java.util.UUID.randomUUID().toString(),
                text = message,
                sender = "wear"
            )
            
            val putDataMapRequest = PutDataMapRequest.create(Constants.PATH_CHAT_MESSAGE)
            putDataMapRequest.dataMap.putString("data", json.encodeToString(chatMessage))
            putDataMapRequest.dataMap.putLong("timestamp", System.currentTimeMillis())
            
            val putDataRequest = putDataMapRequest.asPutDataRequest()
            putDataRequest.setUrgent()
            
            dataClient.putDataItem(putDataRequest).await()
        } catch (e: Exception) {
            // Handle error
        }
    }
    
    suspend fun sendWeatherData(weatherData: WeatherData) {
        try {
            val putDataMapRequest = PutDataMapRequest.create(Constants.PATH_WEATHER)
            putDataMapRequest.dataMap.putString("data", json.encodeToString(weatherData))
            putDataMapRequest.dataMap.putLong("timestamp", System.currentTimeMillis())
            
            val putDataRequest = putDataMapRequest.asPutDataRequest()
            dataClient.putDataItem(putDataRequest).await()
        } catch (e: Exception) {
            // Handle error
        }
    }
    
    suspend fun sendMotivationQuote(quote: MotivationQuote) {
        try {
            val putDataMapRequest = PutDataMapRequest.create(Constants.PATH_MOTIVATION)
            putDataMapRequest.dataMap.putString("data", json.encodeToString(quote))
            putDataMapRequest.dataMap.putLong("timestamp", System.currentTimeMillis())
            
            val putDataRequest = putDataMapRequest.asPutDataRequest()
            dataClient.putDataItem(putDataRequest).await()
        } catch (e: Exception) {
            // Handle error
        }
    }
    
    suspend fun checkMobileConnection(): Boolean {
        return try {
            val capabilityInfo = capabilityClient
                .getCapability(Constants.CAPABILITY_MOBILE, CapabilityClient.FILTER_REACHABLE)
                .await()
            
            capabilityInfo.nodes.isNotEmpty()
        } catch (e: Exception) {
            false
        }
    }
}


