package com.neurotune.wear.data.repository

import android.Manifest
import android.content.Context
import android.content.pm.PackageManager
import androidx.core.content.ContextCompat
import com.neurotune.shared.models.WeatherData
import com.neurotune.wear.data.api.ApiClient
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow

class WeatherRepository(private val context: Context? = null) {
    private val api = ApiClient.weatherApi
    
    // Substitua pela sua chave API do OpenWeatherMap
    // Para produção, considere usar BuildConfig ou recursos do Android
    private val apiKey = "YOUR_API_KEY"
    
    /**
     * Verifica se tem permissão de localização
     */
    private fun hasLocationPermission(): Boolean {
        return context?.let {
            ContextCompat.checkSelfPermission(
                it,
                Manifest.permission.ACCESS_FINE_LOCATION
            ) == PackageManager.PERMISSION_GRANTED ||
            ContextCompat.checkSelfPermission(
                it,
                Manifest.permission.ACCESS_COARSE_LOCATION
            ) == PackageManager.PERMISSION_GRANTED
        } ?: false
    }
    
    fun getCurrentWeather(city: String = "São Paulo"): Flow<WeatherData> = flow {
        try {
            // Verificar se tem API key válida
            if (apiKey != "YOUR_API_KEY" && apiKey.isNotBlank()) {
                val response = api.getCurrentWeather(city, apiKey)
                emit(
                    WeatherData(
                        temperature = response.main.temp,
                        description = response.weather.firstOrNull()?.description ?: "N/A",
                        humidity = response.main.humidity,
                        city = response.name
                    )
                )
            } else {
                // Sem API key, retornar dados padrão
                emit(
                    WeatherData(
                        temperature = 22.0,
                        description = "Configure a API Key",
                        humidity = 60,
                        city = city
                    )
                )
            }
        } catch (e: Exception) {
            // Em caso de erro, retorna dados padrão
            emit(
                WeatherData(
                    temperature = 22.0,
                    description = "Erro ao carregar",
                    humidity = 60,
                    city = city
                )
            )
        }
    }
}

