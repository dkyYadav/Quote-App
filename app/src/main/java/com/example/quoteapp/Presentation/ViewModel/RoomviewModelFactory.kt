package com.example.quoteapp.Presentation.ViewModel

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.quoteapp.Repo.RoomQuoteRepo
import com.example.quoteapp.data.local.QuoteDatabase

class RoomviewModelFactory(
    private val context: Context
) : ViewModelProvider.Factory{
   override fun <T : ViewModel> create(modelClass: Class<T>): T {

        if (modelClass.isAssignableFrom(RoomViewModel::class.java)) {

            val dao = QuoteDatabase.getDatabase(context).quoteDto()
            val repository = RoomQuoteRepo(dao)

            @Suppress("UNCHECKED_CAST")
            return RoomViewModel(repository) as T
        }

        throw IllegalArgumentException("Unknown ViewModel class")
    }
}