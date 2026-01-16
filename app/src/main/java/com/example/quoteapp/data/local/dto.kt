package com.example.quoteapp.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey


@Entity(tableName = "quotes")
data class QuoteEntity (
    @PrimaryKey
    val quote: String,
    val author: String
)