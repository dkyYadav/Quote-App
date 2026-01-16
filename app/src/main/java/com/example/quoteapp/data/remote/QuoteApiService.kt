package com.example.quoteapp.data.remote

import com.example.quoteapp.Model.QuoteDto
import com.example.quoteapp.Model.QuotesDTOItem
import retrofit2.http.GET

interface QuoteApiService {

    @GET("api/quotes")
    suspend fun getQuotes(): List<QuotesDTOItem>
}