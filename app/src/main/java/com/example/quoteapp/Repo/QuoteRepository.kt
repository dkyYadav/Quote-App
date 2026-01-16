package com.example.quoteapp.Repo

import android.util.Log
import com.example.quoteapp.Model.QuotesDTOItem
import com.example.quoteapp.data.remote.QuoteApiService
import com.example.quoteapp.data.remote.RetrofitInstance.Api

class QuoteRepository(
    private val apiService: QuoteApiService
) {
    suspend fun  getQuotes(): List<QuotesDTOItem>{
        val response = Api.getQuotes()
        Log.d("REPO", "Response size = ${response.size}")
        Log.d("REPO", "First quote = ${response[0].q}")
        return response
    }
}