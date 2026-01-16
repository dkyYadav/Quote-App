package com.example.quoteapp.Navigation

import kotlinx.serialization.Serializable

@Serializable
sealed class Routes {

    @Serializable
    object  HomeScreen: Routes()

    @Serializable
    object SaveQuotesScreen: Routes()

    @Serializable
    object QuotesTopBar: Routes()
}