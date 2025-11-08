package com.neurotune.wear.ui.screen

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.wear.compose.material.*
import com.neurotune.shared.models.StressLevel
import com.neurotune.wear.ui.viewmodel.MainViewModel

@Composable
fun HomeScreen(
    viewModel: MainViewModel,
    onNavigateToBreathing: () -> Unit,
    onNavigateToWeather: () -> Unit,
    onNavigateToMotivation: () -> Unit,
    onNavigateToChat: () -> Unit,
    onToggleFocusMode: () -> Unit
) {
    val healthData by viewModel.healthData.collectAsState()
    val isFocusMode by viewModel.isFocusMode.collectAsState()
    
    val stressLevel = healthData?.stressLevel ?: StressLevel.NORMAL
    val heartRate = healthData?.heartRate ?: 0
    val steps = healthData?.steps ?: 0
    
    // Cor baseada no nível de estresse
    val emotionColor = when (stressLevel) {
        StressLevel.LOW -> Color(0xFF4CAF50) // Verde
        StressLevel.NORMAL -> Color(0xFF2196F3) // Azul
        StressLevel.MODERATE -> Color(0xFFFF9800) // Laranja
        StressLevel.HIGH -> Color(0xFFFF5722) // Vermelho
        StressLevel.CRITICAL -> Color(0xFFD32F2F) // Vermelho escuro
    }
    
    ScalingLazyColumn(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        contentPadding = PaddingValues(horizontal = 8.dp, vertical = 32.dp)
    ) {
        item {
            // Círculo pulsante emocional
            EmotionCircle(
                heartRate = heartRate,
                stressLevel = stressLevel,
                emotionColor = emotionColor,
                isFocusMode = isFocusMode,
                onClick = onNavigateToBreathing
            )
        }
        
        item {
            Spacer(modifier = Modifier.height(16.dp))
        }
        
        item {
            Text(
                text = getEmotionText(stressLevel),
                style = MaterialTheme.typography.title3,
                color = emotionColor,
                textAlign = TextAlign.Center
            )
        }
        
        item {
            Spacer(modifier = Modifier.height(8.dp))
        }
        
        item {
            Text(
                text = "${heartRate} bpm",
                style = MaterialTheme.typography.body1,
                textAlign = TextAlign.Center
            )
        }
        
        item {
            Text(
                text = "$steps passos",
                style = MaterialTheme.typography.body2,
                textAlign = TextAlign.Center
            )
        }
        
        item {
            Spacer(modifier = Modifier.height(24.dp))
        }
        
        item {
            Row(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Chip(
                    onClick = onNavigateToWeather,
                    label = { Text("Clima") },
                    modifier = Modifier.weight(1f)
                )
                Chip(
                    onClick = onNavigateToMotivation,
                    label = { Text("Motivação") },
                    modifier = Modifier.weight(1f)
                )
            }
        }
        
        item {
            Spacer(modifier = Modifier.height(8.dp))
        }
        
        item {
            Row(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Chip(
                    onClick = onNavigateToChat,
                    label = { Text("Chat") },
                    modifier = Modifier.weight(1f)
                )
                Chip(
                    onClick = onToggleFocusMode,
                    label = { Text(if (isFocusMode) "Sair Foco" else "Foco") },
                    colors = ChipDefaults.chipColors(
                        backgroundColor = if (isFocusMode) Color(0xFF4CAF50) else MaterialTheme.colors.surface
                    ),
                    modifier = Modifier.weight(1f)
                )
            }
        }
    }
}

@Composable
fun EmotionCircle(
    heartRate: Int,
    stressLevel: StressLevel,
    emotionColor: Color,
    isFocusMode: Boolean,
    onClick: () -> Unit
) {
    var pulseScale by remember { mutableStateOf(1f) }
    
    LaunchedEffect(heartRate) {
        // Animação pulsante baseada na frequência cardíaca
        val pulseDuration = (60000f / heartRate.coerceAtLeast(40)).toLong()
        
        while (true) {
            pulseScale = 1.1f
            kotlinx.coroutines.delay(pulseDuration / 2)
            pulseScale = 1f
            kotlinx.coroutines.delay(pulseDuration / 2)
        }
    }
    
    Box(
        modifier = Modifier
            .size(120.dp)
            .clickable(onClick = onClick)
            .clip(CircleShape)
            .background(emotionColor.copy(alpha = 0.3f)),
        contentAlignment = Alignment.Center
    ) {
        Box(
            modifier = Modifier
                .size((120 * pulseScale).dp)
                .clip(CircleShape)
                .background(emotionColor.copy(alpha = 0.5f))
        )
        Box(
            modifier = Modifier
                .size(80.dp)
                .clip(CircleShape)
                .background(emotionColor)
        ) {
            if (isFocusMode) {
                Text(
                    text = "🧘",
                    modifier = Modifier.align(Alignment.Center),
                    style = MaterialTheme.typography.h4
                )
            }
        }
    }
}

fun getEmotionText(stressLevel: StressLevel): String {
    return when (stressLevel) {
        StressLevel.LOW -> "Muito Calmo"
        StressLevel.NORMAL -> "Equilibrado"
        StressLevel.MODERATE -> "Atenção"
        StressLevel.HIGH -> "Estressado"
        StressLevel.CRITICAL -> "Crítico"
    }
}
