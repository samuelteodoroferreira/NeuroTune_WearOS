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
fun MotivationScreen(
    viewModel: MainViewModel,
    onBack: () -> Unit
) {
    val quote by viewModel.motivationQuote.collectAsState()
    
    ScalingLazyColumn(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 32.dp)
    ) {
        item {
            Text(
                text = "💭",
                style = MaterialTheme.typography.h1,
                modifier = Modifier.padding(bottom = 16.dp)
            )
        }
        
        item {
            Text(
                text = quote?.text ?: "Carregando motivação...",
                style = MaterialTheme.typography.body1,
                textAlign = TextAlign.Center,
                modifier = Modifier.padding(vertical = 8.dp)
            )
        }
        
        item {
            if (quote?.author != null) {
                Text(
                    text = "— ${quote.author}",
                    style = MaterialTheme.typography.caption,
                    textAlign = TextAlign.Center,
                    modifier = Modifier.padding(top = 8.dp)
                )
            }
        }
        
        item {
            Spacer(modifier = Modifier.height(24.dp))
        }
        
        item {
            Button(
                onClick = { viewModel.refreshMotivation() },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Nova Frase")
            }
        }
        
        item {
            Spacer(modifier = Modifier.height(8.dp))
        }
        
        item {
            TextButton(onClick = onBack) {
                Text("Voltar")
            }
        }
    }
}


