package com.neurotune.wear.ui.screen

import androidx.compose.foundation.layout.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.wear.compose.material.*
import com.neurotune.wear.ui.viewmodel.MainViewModel

@Composable
fun WeatherScreen(
    viewModel: MainViewModel,
    onBack: () -> Unit
) {
    val weatherData by viewModel.weatherData.collectAsState()
    
    ScalingLazyColumn(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        contentPadding = PaddingValues(horizontal = 8.dp, vertical = 32.dp)
    ) {
        item {
            Text(
                text = "🌤️",
                style = MaterialTheme.typography.h1,
                modifier = Modifier.padding(bottom = 8.dp)
            )
        }
        
        item {
            Text(
                text = weatherData?.city ?: "Carregando...",
                style = MaterialTheme.typography.title2,
                textAlign = TextAlign.Center
            )
        }
        
        item {
            Spacer(modifier = Modifier.height(16.dp))
        }
        
        item {
            Text(
                text = "${weatherData?.temperature?.toInt() ?: 0}°C",
                style = MaterialTheme.typography.h1,
                textAlign = TextAlign.Center
            )
        }
        
        item {
            Text(
                text = weatherData?.description ?: "",
                style = MaterialTheme.typography.body1,
                textAlign = TextAlign.Center
            )
        }
        
        item {
            Spacer(modifier = Modifier.height(8.dp))
        }
        
        item {
            Text(
                text = "Umidade: ${weatherData?.humidity ?: 0}%",
                style = MaterialTheme.typography.body2,
                textAlign = TextAlign.Center
            )
        }
        
        item {
            Spacer(modifier = Modifier.height(24.dp))
        }
        
        item {
            TextButton(onClick = onBack) {
                Text("Voltar")
            }
        }
    }
}


