package com.neurotune.mobile.ui.screen

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.neurotune.mobile.ui.viewmodel.MobileViewModel

@Composable
fun HealthScreen(
    viewModel: MobileViewModel,
    onBack: () -> Unit
) {
    val healthData by viewModel.healthData.collectAsState()
    
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Text(
            text = "💓 Dados de Saúde",
            style = MaterialTheme.typography.headlineMedium
        )
        
        Spacer(modifier = Modifier.height(24.dp))
        
        Card(
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(
                modifier = Modifier.padding(16.dp)
            ) {
                Text(
                    text = "Frequência Cardíaca",
                    style = MaterialTheme.typography.titleMedium
                )
                Text(
                    text = "${healthData?.heartRate ?: 0} bpm",
                    style = MaterialTheme.typography.headlineLarge,
                    color = when (healthData?.stressLevel) {
                        com.neurotune.shared.models.StressLevel.HIGH -> Color(0xFFFF5722)
                        com.neurotune.shared.models.StressLevel.MODERATE -> Color(0xFFFF9800)
                        else -> Color(0xFF4CAF50)
                    }
                )
            }
        }
        
        Spacer(modifier = Modifier.height(16.dp))
        
        Card(
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(
                modifier = Modifier.padding(16.dp)
            ) {
                Text(
                    text = "Passos",
                    style = MaterialTheme.typography.titleMedium
                )
                Text(
                    text = "${healthData?.steps ?: 0}",
                    style = MaterialTheme.typography.headlineLarge
                )
            }
        }
        
        Spacer(modifier = Modifier.height(16.dp))
        
        Card(
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(
                modifier = Modifier.padding(16.dp)
            ) {
                Text(
                    text = "Nível de Estresse",
                    style = MaterialTheme.typography.titleMedium
                )
                Text(
                    text = healthData?.stressLevel?.toString() ?: "N/A",
                    style = MaterialTheme.typography.headlineMedium
                )
            }
        }
        
        Spacer(modifier = Modifier.height(24.dp))
        
        TextButton(onClick = onBack) {
            Text("Voltar")
        }
    }
}


