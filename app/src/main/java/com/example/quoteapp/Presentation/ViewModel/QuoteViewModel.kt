package com.example.quoteapp.Presentation.ViewModel

import android.util.Log
import android.view.View
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.quoteapp.Model.QuoteDto
import com.example.quoteapp.Model.QuotesDTOItem
import com.example.quoteapp.Repo.QuoteRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class QuoteViewModel(
    private val repository: QuoteRepository
) :  ViewModel(){


    private val _quotes = MutableStateFlow<List<QuotesDTOItem>>(emptyList())
    val quotes: StateFlow<List<QuotesDTOItem>> = _quotes


    private val _loading = MutableStateFlow(false)
    val loading: StateFlow<Boolean> = _loading

    init {
        fetchRandomQuote()
    }

    fun fetchRandomQuote(){
        viewModelScope.launch(Dispatchers.IO) {
            _loading.value = true

            try {
                val response = repository.getQuotes()
                _quotes.value = response

                val randomQuote = response.randomOrNull()

                Log.d("VMAPI", "Author = ${randomQuote?.a}")
                Log.d("VMAPI", "Quote = ${randomQuote?.q}")
                Log.d("VMAPI", "Count = ${randomQuote?.c}")
                Log.d("VMAPI", "HTML = ${randomQuote?.h}")

            }catch (e: Exception){
                Log.e("VMAPI", "Error", e)
            }
            _loading.value = false
        }
    }

    fun reload(){
        fetchRandomQuote()
    }
}