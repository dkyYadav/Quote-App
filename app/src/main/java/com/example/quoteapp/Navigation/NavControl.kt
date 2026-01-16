package com.example.quoteapp.Navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.quoteapp.Presentation.HomeScreen
import com.example.quoteapp.Presentation.QuotesTopBar
import com.example.quoteapp.Presentation.SaveQuotesScreen

@Composable
fun NavControler() {


    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = Routes.HomeScreen
    ) {
        composable<Routes.HomeScreen>{
            HomeScreen(
                navController = navController
            )
        }
        composable <Routes.SaveQuotesScreen>{
            SaveQuotesScreen()
        }
        composable<Routes.QuotesTopBar> {
            QuotesTopBar(
                navHostController = navController
            )
        }
    }
}