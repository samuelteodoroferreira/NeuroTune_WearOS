package com.neurotune.wear.ui.screen

import androidx.compose.animation.core.*
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Pause
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.wear.compose.material.*
import com.neurotune.wear.ui.viewmodel.BreathingPhase
import com.neurotune.wear.ui.viewmodel.BreathingViewModel

@Composable
fun BreathingScreen(
    viewModel: BreathingViewModel,
    onBack: () -> Unit
) {
    val breathingState by viewModel.breathingState.collectAsState()
    
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        // Círculo de respiração animado
        BreathingCircle(
            phase = breathingState.phase,
            progress = breathingState.progress,
            isActive = breathingState.isActive
        )
        
        Spacer(modifier = Modifier.height(24.dp))
        
        // Texto da fase
        Text(
            text = getPhaseText(breathingState.phase),
            style = MaterialTheme.typography.title2,
            textAlign = TextAlign.Center,
            color = when (breathingState.phase) {
                BreathingPhase.INHALE -> Color(0xFF4CAF50)
                BreathingPhase.HOLD -> Color(0xFF2196F3)
                BreathingPhase.EXHALE -> Color(0xFFFF9800)
                BreathingPhase.PAUSE -> Color(0xFF9E9E9E)
                BreathingPhase.IDLE -> Color(0xFF9E9E9E)
            }
        )
        
        Spacer(modifier = Modifier.height(16.dp))
        
        // Frequência cardíaca
        Text(
            text = "${breathingState.currentHeartRate} bpm",
            style = MaterialTheme.typography.body1,
            textAlign = TextAlign.Center
        )
        
        if (breathingState.initialHeartRate > 0) {
            val reduction = breathingState.initialHeartRate - breathingState.currentHeartRate
            if (reduction > 0) {
                Text(
                    text = "↓ ${reduction} bpm",
                    style = MaterialTheme.typography.body2,
                    color = Color(0xFF4CAF50),
                    textAlign = TextAlign.Center
                )
            }
        }
        
        Spacer(modifier = Modifier.height(24.dp))
        
        // Botão de controle
        Button(
            onClick = {
                if (breathingState.isActive) {
                    viewModel.stopBreathingSession()
                } else {
                    viewModel.startBreathingSession()
                }
            },
            modifier = Modifier.size(48.dp)
        ) {
            Icon(
                imageVector = if (breathingState.isActive) Icons.Default.Pause else Icons.Default.PlayArrow,
                contentDescription = if (breathingState.isActive) "Pausar" else "Iniciar"
            )
        }
        
        Spacer(modifier = Modifier.height(16.dp))
        
        // Botão voltar
        TextButton(onClick = onBack) {
            Text("Voltar")
        }
    }
}

@Composable
fun BreathingCircle(
    phase: BreathingPhase,
    progress: Float,
    isActive: Boolean
) {
    val infiniteTransition = rememberInfiniteTransition(label = "breathing")
    
    val scale by infiniteTransition.animateFloat(
        initialValue = 0.8f,
        targetValue = 1.2f,
        animationSpec = when (phase) {
            BreathingPhase.INHALE -> tween(4000, easing = LinearEasing)
            BreathingPhase.HOLD -> spring(dampingRatio = Spring.DampingRatioHighBouncy)
            BreathingPhase.EXHALE -> tween(6000, easing = LinearEasing)
            BreathingPhase.PAUSE -> spring(dampingRatio = Spring.DampingRatioHighBouncy)
            BreathingPhase.IDLE -> spring(dampingRatio = Spring.DampingRatioHighBouncy)
        },
        label = "scale"
    )
    
    val alpha by infiniteTransition.animateFloat(
        initialValue = 0.3f,
        targetValue = 0.8f,
        animationSpec = when (phase) {
            BreathingPhase.INHALE -> tween(4000, easing = LinearEasing)
            BreathingPhase.HOLD -> spring(dampingRatio = Spring.DampingRatioHighBouncy)
            BreathingPhase.EXHALE -> tween(6000, easing = LinearEasing)
            BreathingPhase.PAUSE -> spring(dampingRatio = Spring.DampingRatioHighBouncy)
            BreathingPhase.IDLE -> spring(dampingRatio = Spring.DampingRatioHighBouncy)
        },
        label = "alpha"
    )
    
    val color = when (phase) {
        BreathingPhase.INHALE -> Color(0xFF4CAF50) // Verde
        BreathingPhase.HOLD -> Color(0xFF2196F3) // Azul
        BreathingPhase.EXHALE -> Color(0xFFFF9800) // Laranja
        BreathingPhase.PAUSE -> Color(0xFF9E9E9E) // Cinza
        BreathingPhase.IDLE -> Color(0xFF9E9E9E) // Cinza
    }
    
    Box(
        modifier = Modifier
            .size(150.dp)
            .scale(if (isActive) scale else 1f),
        contentAlignment = Alignment.Center
    ) {
        // Círculo externo (pulsante)
        Box(
            modifier = Modifier
                .size(150.dp)
                .clip(CircleShape)
                .background(color.copy(alpha = alpha * 0.3f))
        )
        
        // Círculo médio
        Box(
            modifier = Modifier
                .size(120.dp)
                .clip(CircleShape)
                .background(color.copy(alpha = alpha * 0.5f))
        )
        
        // Círculo interno
        Box(
            modifier = Modifier
                .size(90.dp)
                .clip(CircleShape)
                .background(color.copy(alpha = alpha))
        )
    }
}

fun getPhaseText(phase: BreathingPhase): String {
    return when (phase) {
        BreathingPhase.INHALE -> "Inspire"
        BreathingPhase.HOLD -> "Segure"
        BreathingPhase.EXHALE -> "Expire"
        BreathingPhase.PAUSE -> "Pausa"
        BreathingPhase.IDLE -> "Pronto"
    }
}


