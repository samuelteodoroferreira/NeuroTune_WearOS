package com.neurotune.wear.data.api

import retrofit2.http.GET

interface QuoteApi {
    @GET("today")
    suspend fun getTodayQuote(): List<QuoteResponse>
}

data class QuoteResponse(
    val q: String, // quote text
    val a: String? = null // author
)
