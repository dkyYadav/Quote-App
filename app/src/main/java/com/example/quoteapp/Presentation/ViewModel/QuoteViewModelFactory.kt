package com.example.quoteapp.Presentation.ViewModel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.quoteapp.Repo.QuoteRepository
import com.example.quoteapp.data.remote.RetrofitInstance

class QuoteViewModelFactory : ViewModelProvider.Factory {

    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        return QuoteViewModel(
            QuoteRepository(RetrofitInstance.Api)
        ) as T
    }
}