package com.neurotune.mobile.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.neurotune.shared.models.ChatMessage
import com.neurotune.shared.models.HealthData
import com.neurotune.shared.models.MotivationQuote
import com.neurotune.shared.models.WeatherData
import com.neurotune.mobile.data.datalayer.MobileDataLayerService
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import org.greenrobot.eventbus.EventBus
import org.greenrobot.eventbus.Subscribe

class MobileViewModel(
    private val dataLayerService: MobileDataLayerService
) : ViewModel() {
    
    private val _healthData = MutableStateFlow<HealthData?>(null)
    val healthData: StateFlow<HealthData?> = _healthData.asStateFlow()
    
    private val _weatherData = MutableStateFlow<WeatherData?>(null)
    val weatherData: StateFlow<WeatherData?> = _weatherData.asStateFlow()
    
    private val _motivationQuote = MutableStateFlow<MotivationQuote?>(null)
    val motivationQuote: StateFlow<MotivationQuote?> = _motivationQuote.asStateFlow()
    
    private val _chatMessages = MutableStateFlow<List<ChatMessage>>(emptyList())
    val chatMessages: StateFlow<List<ChatMessage>> = _chatMessages.asStateFlow()
    
    private val _isConnected = MutableStateFlow(false)
    val isConnected: StateFlow<Boolean> = _isConnected.asStateFlow()
    
    init {
        EventBus.getDefault().register(this)
        checkConnection()
    }
    
    override fun onCleared() {
        super.onCleared()
        EventBus.getDefault().unregister(this)
    }
    
    @Subscribe
    fun onHealthDataReceived(healthData: HealthData) {
        _healthData.value = healthData
    }
    
    @Subscribe
    fun onChatMessageReceived(chatMessage: ChatMessage) {
        _chatMessages.value = _chatMessages.value + chatMessage
    }
    
    @Subscribe
    fun onWeatherDataReceived(weatherData: WeatherData) {
        _weatherData.value = weatherData
    }
    
    @Subscribe
    fun onMotivationQuoteReceived(quote: MotivationQuote) {
        _motivationQuote.value = quote
    }
    
    fun sendChatMessage(message: String) {
        viewModelScope.launch {
            dataLayerService.sendChatMessage(message)
            
            val chatMessage = ChatMessage(
                id = java.util.UUID.randomUUID().toString(),
                text = message,
                sender = "mobile"
            )
            _chatMessages.value = _chatMessages.value + chatMessage
        }
    }
    
    private fun checkConnection() {
        viewModelScope.launch {
            _isConnected.value = dataLayerService.checkWearConnection()
        }
    }
}


