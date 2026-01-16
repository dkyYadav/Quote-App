package com.example.quoteapp.Presentation.ViewModel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.quoteapp.Repo.QuoteRepository
import com.example.quoteapp.Repo.RoomQuoteRepo
import kotlinx.coroutines.launch

class RoomViewModel(
    private val repo: RoomQuoteRepo
): ViewModel() {

    val savedQuotes = repo.savedQuotes

    fun saveQuote(q: String, a: String){
        viewModelScope.launch {
            repo.saveQuote(q,a)
        }
    }

    fun deleteQuote(q: String){
        viewModelScope.launch {
            repo.deleteQuote(q)
        }
    }

}