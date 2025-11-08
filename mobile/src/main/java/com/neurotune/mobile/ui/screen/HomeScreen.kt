package com.neurotune.mobile.ui.screen

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.neurotune.mobile.ui.viewmodel.MobileViewModel

@Composable
fun HomeScreen(
    viewModel: MobileViewModel,
    onNavigateToHealth: () -> Unit,
    onNavigateToChat: () -> Unit,
    onNavigateToWeather: () -> Unit,
    onNavigateToMotivation: () -> Unit
) {
    val isConnected by viewModel.isConnected.collectAsState()
    val healthData by viewModel.healthData.collectAsState()
    
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "🧠 NeuroTune",
            style = MaterialTheme.typography.headlineLarge
        )
        
        Spacer(modifier = Modifier.height(8.dp))
        
        Text(
            text = if (isConnected) "✅ Conectado" else "❌ Desconectado",
            style = MaterialTheme.typography.bodyLarge
        )
        
        Spacer(modifier = Modifier.height(24.dp))
        
        if (healthData != null) {
            Card(
                modifier = Modifier.fillMaxWidth(),
                onClick = onNavigateToHealth
            ) {
                Column(
                    modifier = Modifier.padding(16.dp)
                ) {
                    Text(
                        text = "💓 Batimentos: ${healthData?.heartRate ?: 0} bpm",
                        style = MaterialTheme.typography.titleMedium
                    )
                    Text(
                        text = "👣 Passos: ${healthData?.steps ?: 0}",
                        style = MaterialTheme.typography.bodyMedium
                    )
                    Text(
                        text = "😰 Estresse: ${healthData?.stressLevel}",
                        style = MaterialTheme.typography.bodyMedium
                    )
                }
            }
        }
        
        Spacer(modifier = Modifier.height(16.dp))
        
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Button(
                onClick = onNavigateToChat,
                modifier = Modifier.weight(1f)
            ) {
                Text("💬 Chat")
            }
            Button(
                onClick = onNavigateToWeather,
                modifier = Modifier.weight(1f)
            ) {
                Text("🌤️ Clima")
            }
        }
        
        Spacer(modifier = Modifier.height(8.dp))
        
        Button(
            onClick = onNavigateToMotivation,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("💭 Motivação")
        }
    }
}


