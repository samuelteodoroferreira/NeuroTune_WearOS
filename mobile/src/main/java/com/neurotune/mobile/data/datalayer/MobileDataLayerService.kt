package com.neurotune.mobile.data.datalayer

import android.content.Context
import com.google.android.gms.wearable.CapabilityClient
import com.google.android.gms.wearable.DataClient
import com.google.android.gms.wearable.DataMap
import com.google.android.gms.wearable.PutDataMapRequest
import com.google.android.gms.wearable.Wearable
import com.neurotune.shared.Constants
import com.neurotune.shared.models.ChatMessage
import kotlinx.coroutines.tasks.await
import kotlinx.serialization.encodeToString
import kotlinx.serialization.json.Json

class MobileDataLayerService(private val context: Context) {
    private val dataClient: DataClient = Wearable.getDataClient(context)
    private val capabilityClient: CapabilityClient = Wearable.getCapabilityClient(context)
    private val json = Json { ignoreUnknownKeys = true }
    
    suspend fun sendChatMessage(message: String) {
        try {
            val chatMessage = ChatMessage(
                id = java.util.UUID.randomUUID().toString(),
                text = message,
                sender = "mobile"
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
    
    suspend fun checkWearConnection(): Boolean {
        return try {
            val capabilityInfo = capabilityClient
                .getCapability(Constants.CAPABILITY_WEAR, CapabilityClient.FILTER_REACHABLE)
                .await()
            
            capabilityInfo.nodes.isNotEmpty()
        } catch (e: Exception) {
            false
        }
    }
}


