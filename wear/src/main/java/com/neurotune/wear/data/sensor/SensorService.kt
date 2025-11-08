package com.neurotune.wear.data.sensor

import android.app.Activity
import android.content.Context
import android.hardware.Sensor
import android.hardware.SensorEvent
import android.hardware.SensorEventListener
import android.hardware.SensorManager
import androidx.health.services.client.HealthServicesClient
import androidx.health.services.client.data.DataType
import androidx.health.services.client.data.HeartRateAccuracy
import androidx.health.services.client.data.HealthData
import androidx.health.services.client.data.HealthEvent
import androidx.health.services.client.data.SampleDataPoint
import androidx.health.services.client.measure.DataTypesContainer
import androidx.health.services.client.measure.MeasureClient
import androidx.health.services.client.measure.MeasureCallback
import com.neurotune.shared.Constants
import com.neurotune.shared.models.HealthData
import com.neurotune.shared.models.StressLevel
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow
import kotlinx.coroutines.tasks.await

class SensorService(private val context: Context) {
    private val sensorManager = context.getSystemService(Context.SENSOR_SERVICE) as SensorManager
    private val accelerometer = sensorManager.getDefaultSensor(Sensor.TYPE_ACCELEROMETER)
    private var stepCount = 0
    private var lastStepTime = 0L
    
    private val healthServicesClient = HealthServicesClient.getOrCreate(context)
    private val measureClient = healthServicesClient.measureClient
    
    fun getHeartRateFlow(): Flow<Int> = callbackFlow {
        val callback = object : MeasureCallback {
            override fun onAvailabilityChanged(dataType: DataType, availability: Boolean) {
                // Handle availability changes
            }
            
            override fun onDataReceived(data: HealthData) {
                val heartRateData = data.dataPoints.filter { 
                    it.dataType == DataType.HEART_RATE_BPM 
                }
                
                heartRateData.forEach { dataPoint ->
                    if (dataPoint is SampleDataPoint<*>) {
                        val value = dataPoint.value
                        if (value is Number) {
                            trySend(value.toInt())
                        }
                    }
                }
            }
            
            override fun onRegistrationComplete(dataType: DataType) {
                // Registration complete
            }
        }
        
        try {
            measureClient.registerMeasureCallback(
                DataTypesContainer(setOf(DataType.HEART_RATE_BPM)),
                callback
            ).await()
        } catch (e: Exception) {
            close(e)
            return@callbackFlow
        }
        
        awaitClose {
            try {
                measureClient.unregisterMeasureCallback(callback).await()
            } catch (e: Exception) {
                // Handle error
            }
        }
    }
    
    fun getStepsFlow(): Flow<Int> = callbackFlow {
        val stepDetector = object : SensorEventListener {
            override fun onSensorChanged(event: SensorEvent?) {
                if (event?.sensor?.type == Sensor.TYPE_STEP_DETECTOR) {
                    val currentTime = System.currentTimeMillis()
                    if (currentTime - lastStepTime > 1000) { // Evitar duplicatas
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
        
        val stepSensor = sensorManager.getDefaultSensor(Sensor.TYPE_STEP_DETECTOR)
        if (stepSensor != null) {
            sensorManager.registerListener(
                stepDetector,
                stepSensor,
                SensorManager.SENSOR_DELAY_NORMAL
            )
        } else {
            // Fallback: simular passos (para desenvolvimento)
            trySend(0)
        }
        
        awaitClose {
            sensorManager.unregisterListener(stepDetector)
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
    
    fun getHealthDataFlow(): Flow<HealthData> = callbackFlow {
        var currentHeartRate = 0
        var currentSteps = 0
        
        val heartRateFlow = getHeartRateFlow()
        val stepsFlow = getStepsFlow()
        
        // Combine os dois fluxos
        kotlinx.coroutines.coroutineScope {
            val heartRateJob = kotlinx.coroutines.launch {
                heartRateFlow.collect { hr ->
                    currentHeartRate = hr
                    trySend(
                        HealthData(
                            heartRate = currentHeartRate,
                            steps = currentSteps,
                            stressLevel = calculateStressLevel(currentHeartRate)
                        )
                    )
                }
            }
            
            val stepsJob = kotlinx.coroutines.launch {
                stepsFlow.collect { steps ->
                    currentSteps = steps
                    trySend(
                        HealthData(
                            heartRate = currentHeartRate,
                            steps = currentSteps,
                            stressLevel = calculateStressLevel(currentHeartRate)
                        )
                    )
                }
            }
            
            awaitClose {
                heartRateJob.cancel()
                stepsJob.cancel()
            }
        }
    }
}


