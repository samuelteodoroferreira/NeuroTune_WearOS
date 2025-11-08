package com.neurotune.wear.data.sensor

import android.Manifest
import android.content.Context
import android.content.pm.PackageManager
import android.hardware.Sensor
import android.hardware.SensorEvent
import android.hardware.SensorEventListener
import android.hardware.SensorManager
import androidx.core.content.ContextCompat
import com.neurotune.shared.models.HealthData
import com.neurotune.shared.models.StressLevel
import com.neurotune.shared.Constants
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.delay

class SimpleSensorService(private val context: Context) {
    private val sensorManager = context.getSystemService(Context.SENSOR_SERVICE) as SensorManager
    private var stepCount = 0
    private var lastStepTime = 0L
    
    /**
     * Verifica se as permissões necessárias foram concedidas
     */
    private fun hasPermission(permission: String): Boolean {
        return ContextCompat.checkSelfPermission(context, permission) == PackageManager.PERMISSION_GRANTED
    }
    
    /**
     * Verifica se pode acessar sensores de batimento cardíaco
     */
    private fun canAccessHeartRate(): Boolean {
        return hasPermission(Manifest.permission.BODY_SENSORS)
    }
    
    /**
     * Verifica se pode acessar sensores de passos
     */
    private fun canAccessSteps(): Boolean {
        return hasPermission(Manifest.permission.ACTIVITY_RECOGNITION)
    }
    
    fun getHeartRateFlow(): Flow<Int> {
        if (canAccessHeartRate()) {
            // Tentar acessar sensor real de batimento cardíaco
            val heartRateSensor = sensorManager.getDefaultSensor(Sensor.TYPE_HEART_RATE)
            if (heartRateSensor != null) {
                // Sensor disponível, usar callbackFlow para dados reais
                return callbackFlow {
                    val heartRateListener = object : SensorEventListener {
                        override fun onSensorChanged(event: SensorEvent?) {
                            if (event?.sensor?.type == Sensor.TYPE_HEART_RATE) {
                                val heartRate = event.values[0].toInt()
                                if (heartRate > 0) {
                                    trySend(heartRate)
                                }
                            }
                        }
                        
                        override fun onAccuracyChanged(sensor: Sensor?, accuracy: Int) {
                            // Handle accuracy changes
                        }
                    }
                    
                    sensorManager.registerListener(
                        heartRateListener,
                        heartRateSensor,
                        SensorManager.SENSOR_DELAY_NORMAL
                    )
                    
                    awaitClose {
                        sensorManager.unregisterListener(heartRateListener)
                    }
                }
            }
        }
        
        // Fallback: usar simulação se não tiver permissão ou sensor não disponível
        return flow {
            var simulatedHeartRate = 72
            while (true) {
                simulatedHeartRate = (60..100).random()
                emit(simulatedHeartRate)
                delay(Constants.HEART_RATE_UPDATE_INTERVAL_MS)
            }
        }
    }
    
    fun getStepsFlow(): Flow<Int> {
        if (!canAccessSteps()) {
            // Sem permissão, usar simulação
            return flow {
                var simulatedSteps = 0
                while (true) {
                    delay(Constants.STEPS_UPDATE_INTERVAL_MS)
                    simulatedSteps += (1..5).random()
                    emit(simulatedSteps)
                }
            }
        }
        
        val stepSensor = sensorManager.getDefaultSensor(Sensor.TYPE_STEP_DETECTOR)
        
        return if (stepSensor != null) {
            callbackFlow {
                val stepDetector = object : SensorEventListener {
                    override fun onSensorChanged(event: SensorEvent?) {
                        if (event?.sensor?.type == Sensor.TYPE_STEP_DETECTOR) {
                            val currentTime = System.currentTimeMillis()
                            if (currentTime - lastStepTime > 1000) {
                                stepCount++
                                lastStepTime = currentTime
                                trySend(stepCount)
                            }
                        }
                    }
                    
                    override fun onAccuracyChanged(sensor: Sensor?, accuracy: Int) {
                        // Handle accuracy changes
                    }
                }
                
                sensorManager.registerListener(
                    stepDetector,
                    stepSensor,
                    SensorManager.SENSOR_DELAY_NORMAL
                )
                
                awaitClose {
                    sensorManager.unregisterListener(stepDetector)
                }
            }
        } else {
            // Sensor não disponível, usar simulação
            flow {
                var simulatedSteps = 0
                while (true) {
                    delay(Constants.STEPS_UPDATE_INTERVAL_MS)
                    simulatedSteps += (1..5).random()
                    emit(simulatedSteps)
                }
            }
        }
    }
    
    fun calculateStressLevel(heartRate: Int): StressLevel {
        return when {
            heartRate >= Constants.HIGH_STRESS_HR_THRESHOLD -> StressLevel.HIGH
            heartRate >= Constants.MODERATE_STRESS_HR_THRESHOLD -> StressLevel.MODERATE
            heartRate >= Constants.LOW_STRESS_HR_THRESHOLD -> StressLevel.NORMAL
            else -> StressLevel.LOW
        }
    }
    
    fun getHealthDataFlow(): Flow<HealthData> = combine(
        getHeartRateFlow(),
        getStepsFlow()
    ) { heartRate, steps ->
        HealthData(
            heartRate = heartRate,
            steps = steps,
            stressLevel = calculateStressLevel(heartRate)
        )
    }
}
