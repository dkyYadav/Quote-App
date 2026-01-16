package com.example.quoteapp.Repo

import android.util.Log
import com.example.quoteapp.data.local.QuoteDoa
import com.example.quoteapp.data.local.QuoteEntity

class RoomQuoteRepo(private val dao: QuoteDoa) {
    val savedQuotes = dao.getAllQuotes()

    suspend fun saveQuote(q: String,a: String){
        dao.insertQuote(
            QuoteEntity(
                quote = q,
                author = a
            )
        )
        Log.d("ROOM_SAVE", "Quote saved: $q - $a")
    }

    suspend fun deleteQuote(q: String){
        dao.deleteQuote(q)
    }

    suspend fun issaved(q: String): Boolean{
        return dao.isQuoteSaved(q)
    }
}