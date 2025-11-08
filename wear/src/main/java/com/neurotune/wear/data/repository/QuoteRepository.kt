package com.neurotune.wear.data.repository

import com.neurotune.shared.models.MotivationQuote
import com.neurotune.wear.data.api.ApiClient
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow

class QuoteRepository {
    private val api = ApiClient.quoteApi
    
    fun getDailyMotivation(): Flow<MotivationQuote> = flow {
        try {
            val response = api.getTodayQuote()
            if (response.isNotEmpty()) {
                val quote = response.first()
                emit(
                    MotivationQuote(
                        text = quote.q,
                        author = quote.a
                    )
                )
            } else {
                throw Exception("Empty response")
            }
        } catch (e: Exception) {
            // Frases de fallback
            val fallbackQuotes = listOf(
                MotivationQuote("Respire fundo. Você está no controle.", "NeuroTune"),
                MotivationQuote("Cada momento é uma nova oportunidade.", "NeuroTune"),
                MotivationQuote("A calma vem de dentro.", "NeuroTune")
            )
            emit(fallbackQuotes.random())
        }
    }
}
