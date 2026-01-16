package com.example.quoteapp.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface QuoteDoa {
    @Insert(onConflict = OnConflictStrategy.Companion.IGNORE)
    suspend fun insertQuote(quote: QuoteEntity)

    @Query("DELETE FROM quotes WHERE quote = :quoteText")
    suspend fun deleteQuote(quoteText: String)

    @Query("SELECT * FROM quotes ORDER BY rowid DESC")
    fun getAllQuotes(): Flow<List<QuoteEntity>>

    @Query("SELECT EXISTS(SELECT 1 FROM quotes WHERE quote = :quoteText)")
    suspend fun isQuoteSaved(quoteText: String): Boolean
}