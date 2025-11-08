package com.neurotune.wear.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.neurotune.shared.models.HealthData
import com.neurotune.shared.models.MotivationQuote
import com.neurotune.shared.models.WeatherData
import com.neurotune.wear.data.datalayer.DataLayerService
import com.neurotune.wear.data.repository.QuoteRepository
import com.neurotune.wear.data.repository.WeatherRepository
import com.neurotune.wear.data.sensor.SimpleSensorService as SensorService
import com.neurotune.shared.models.ChatMessage
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import org.greenrobot.eventbus.EventBus
import org.greenrobot.eventbus.Subscribe

class MainViewModel(
    private val sensorService: SensorService,
    private val dataLayerService: DataLayerService,
    private val weatherRepository: WeatherRepository,
    private val quoteRepository: QuoteRepository
) : ViewModel() {
    
    private val _healthData = MutableStateFlow<HealthData?>(null)
    val healthData: StateFlow<HealthData?> = _healthData.asStateFlow()
    
    private val _weatherData = MutableStateFlow<WeatherData?>(null)
    val weatherData: StateFlow<WeatherData?> = _weatherData.asStateFlow()
    
    private val _motivationQuote = MutableStateFlow<MotivationQuote?>(null)
    val motivationQuote: StateFlow<MotivationQuote?> = _motivationQuote.asStateFlow()
    
    private val _isConnected = MutableStateFlow(false)
    val isConnected: StateFlow<Boolean> = _isConnected.asStateFlow()
    
    private val _isFocusMode = MutableStateFlow(false)
    val isFocusMode: StateFlow<Boolean> = _isFocusMode.asStateFlow()
    
    private val _chatMessages = MutableStateFlow<List<ChatMessage>>(emptyList())
    val chatMessages: StateFlow<List<ChatMessage>> = _chatMessages.asStateFlow()
    
    init {
        EventBus.getDefault().register(this)
        startHealthMonitoring()
        loadWeather()
        loadMotivation()
        checkConnection()
    }
    
    @Subscribe
    fun onChatMessageReceived(chatMessage: ChatMessage) {
        viewModelScope.launch {
            _chatMessages.value = _chatMessages.value + chatMessage
        }
    }
    
    override fun onCleared() {
        super.onCleared()
        EventBus.getDefault().unregister(this)
    }
    
    private fun startHealthMonitoring() {
        viewModelScope.launch {
            sensorService.getHealthDataFlow().collect { data ->
                _healthData.value = data
                // Enviar dados para o mobile
                dataLayerService.sendHealthData(data)
            }
        }
    }
    
    private fun loadWeather() {
        viewModelScope.launch {
            weatherRepository.getCurrentWeather().collect { data ->
                _weatherData.value = data
                dataLayerService.sendWeatherData(data)
            }
        }
    }
    
    private fun loadMotivation() {
        viewModelScope.launch {
            quoteRepository.getDailyMotivation().collect { quote ->
                _motivationQuote.value = quote
                dataLayerService.sendMotivationQuote(quote)
            }
        }
    }
    
    private fun checkConnection() {
        viewModelScope.launch {
            _isConnected.value = dataLayerService.checkMobileConnection()
        }
    }
    
    fun sendChatMessage(message: String) {
        viewModelScope.launch {
            dataLayerService.sendChatMessage(message)
        }
    }
    
    fun toggleFocusMode() {
        _isFocusMode.value = !_isFocusMode.value
    }
    
    fun refreshMotivation() {
        loadMotivation()
    }
}
