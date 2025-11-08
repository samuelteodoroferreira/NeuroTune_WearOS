package com.neurotune.wear.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.neurotune.shared.models.BreathingSession
import com.neurotune.wear.data.datalayer.DataLayerService
import com.neurotune.wear.data.sensor.SimpleSensorService as SensorService
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

data class BreathingState(
    val isActive: Boolean = false,
    val phase: BreathingPhase = BreathingPhase.IDLE,
    val progress: Float = 0f,
    val initialHeartRate: Int = 0,
    val currentHeartRate: Int = 0
)

enum class BreathingPhase {
    IDLE,
    INHALE,
    HOLD,
    EXHALE,
    PAUSE
}

class BreathingViewModel(
    private val sensorService: SensorService,
    private val dataLayerService: DataLayerService
) : ViewModel() {
    
    private val _breathingState = MutableStateFlow(BreathingState())
    val breathingState: StateFlow<BreathingState> = _breathingState.asStateFlow()
    
    private var breathingJob: Job? = null
    
    fun startBreathingSession() {
        if (_breathingState.value.isActive) return
        
        viewModelScope.launch {
            // Capturar frequência cardíaca inicial
            var initialHR = 0
            sensorService.getHeartRateFlow().collect { hr ->
                if (initialHR == 0) {
                    initialHR = hr
                    _breathingState.value = _breathingState.value.copy(
                        isActive = true,
                        initialHeartRate = hr,
                        currentHeartRate = hr,
                        phase = BreathingPhase.INHALE
                    )
                    startBreathingCycle()
                } else {
                    _breathingState.value = _breathingState.value.copy(currentHeartRate = hr)
                }
            }
        }
    }
    
    private fun startBreathingCycle() {
        breathingJob?.cancel()
        breathingJob = viewModelScope.launch {
            while (_breathingState.value.isActive) {
                // Inalar - 4 segundos
                animatePhase(BreathingPhase.INHALE, 4000)
                
                // Segurar - 4 segundos
                animatePhase(BreathingPhase.HOLD, 4000)
                
                // Exalar - 6 segundos
                animatePhase(BreathingPhase.EXHALE, 6000)
                
                // Pausa - 2 segundos
                animatePhase(BreathingPhase.PAUSE, 2000)
            }
        }
    }
    
    private suspend fun animatePhase(phase: BreathingPhase, duration: Long) {
        _breathingState.value = _breathingState.value.copy(phase = phase)
        
        val steps = 60
        val stepDuration = duration / steps
        
        for (i in 0..steps) {
            val progress = i.toFloat() / steps
            _breathingState.value = _breathingState.value.copy(progress = progress)
            delay(stepDuration)
        }
    }
    
    fun stopBreathingSession() {
        breathingJob?.cancel()
        val session = _breathingState.value
        
        viewModelScope.launch {
            val stressReduction = if (session.initialHeartRate > 0) {
                val reduction = session.initialHeartRate - session.currentHeartRate
                (reduction.toFloat() / session.initialHeartRate) * 100f
            } else {
                0f
            }
            
            val breathingSession = BreathingSession(
                duration = 60, // 1 minuto
                initialHeartRate = session.initialHeartRate,
                finalHeartRate = session.currentHeartRate,
                stressReduction = stressReduction.coerceIn(0f, 100f)
            )
            
            // Enviar sessão para o mobile
            // dataLayerService.sendBreathingSession(breathingSession)
            
            _breathingState.value = BreathingState()
        }
    }
}
