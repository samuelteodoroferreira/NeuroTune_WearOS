package com.neurotune.wear.service

import android.util.Log
import com.google.android.gms.wearable.DataEvent
import com.google.android.gms.wearable.DataEventBuffer
import com.google.android.gms.wearable.DataMapItem
import com.google.android.gms.wearable.WearableListenerService
import com.neurotune.shared.Constants
import com.neurotune.shared.models.ChatMessage
import kotlinx.serialization.json.Json
import org.greenrobot.eventbus.EventBus

class DataLayerListenerService : WearableListenerService() {
    private val json = Json { ignoreUnknownKeys = true }
    
    override fun onDataChanged(dataEvents: DataEventBuffer) {
        super.onDataChanged(dataEvents)
        
        for (event in dataEvents) {
            if (event.type == DataEvent.TYPE_CHANGED) {
                val dataMapItem = DataMapItem.fromDataItem(event.dataItem)
                val path = event.dataItem.uri.path
                val dataString = dataMapItem.dataMap.getString("data")
                
                when (path) {
                    Constants.PATH_CHAT_MESSAGE -> {
                        try {
                            val chatMessage = json.decodeFromString<ChatMessage>(dataString)
                            EventBus.getDefault().post(chatMessage)
                            Log.d("DataLayer", "Chat message received: $chatMessage")
                        } catch (e: Exception) {
                            Log.e("DataLayer", "Error parsing chat message", e)
                        }
                    }
                }
            }
        }
    }
}


