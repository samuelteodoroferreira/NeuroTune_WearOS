package com.neurotune.wear.ui.screen

import androidx.compose.foundation.layout.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.wear.compose.material.*
import com.neurotune.wear.ui.viewmodel.MainViewModel

@Composable
fun ChatScreen(
    viewModel: MainViewModel,
    onBack: () -> Unit
) {
    val isConnected by viewModel.isConnected.collectAsState()
    var messageText by remember { mutableStateOf("") }
    
    ScalingLazyColumn(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        contentPadding = PaddingValues(horizontal = 8.dp, vertical = 32.dp)
    ) {
        item {
            Text(
                text = "💬",
                style = MaterialTheme.typography.h1,
                modifier = Modifier.padding(bottom = 16.dp)
            )
        }
        
        item {
            Text(
                text = if (isConnected) "Conectado" else "Desconectado",
                style = MaterialTheme.typography.body2,
                color = if (isConnected) Color(0xFF4CAF50) else Color(0xFFFF5722),
                textAlign = TextAlign.Center
            )
        }
        
        item {
            Spacer(modifier = Modifier.height(16.dp))
        }
        
        item {
            Text(
                text = "Mini Chat",
                style = MaterialTheme.typography.title2,
                textAlign = TextAlign.Center
            )
        }
        
        item {
            Spacer(modifier = Modifier.height(24.dp))
        }
        
        item {
            // Mensagens rápidas
            Column(
                verticalArrangement = Arrangement.spacedBy(8.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                QuickMessageButton("Olá! 👋") {
                    viewModel.sendChatMessage("Olá! 👋")
                }
                QuickMessageButton("Tudo bem?") {
                    viewModel.sendChatMessage("Tudo bem?")
                }
                QuickMessageButton("Estou calmo") {
                    viewModel.sendChatMessage("Estou calmo")
                }
                QuickMessageButton("Preciso relaxar") {
                    viewModel.sendChatMessage("Preciso relaxar")
                }
            }
        }
        
        item {
            Spacer(modifier = Modifier.height(16.dp))
        }
        
        item {
            TextButton(onClick = onBack) {
                Text("Voltar")
            }
        }
    }
}

@Composable
fun QuickMessageButton(
    text: String,
    onClick: () -> Unit
) {
    Button(
        onClick = onClick,
        modifier = Modifier.fillMaxWidth()
    ) {
        Text(text, style = MaterialTheme.typography.body2)
    }
}
