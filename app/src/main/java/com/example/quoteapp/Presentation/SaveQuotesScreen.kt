package com.example.quoteapp.Presentation

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Share
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.quoteapp.Presentation.ViewModel.RoomViewModel
import com.example.quoteapp.Presentation.ViewModel.RoomviewModelFactory

@Composable
fun SaveQuotesScreen(
){


    val context = LocalContext.current
    val roomViewModel: RoomViewModel = viewModel(
        factory = RoomviewModelFactory(context)
    )
    val savedQuotes = roomViewModel
        .savedQuotes
        .collectAsState(initial = emptyList())

    Scaffold(modifier = Modifier.padding(10.dp)) { paddingvalue ->


        if (savedQuotes.value.isEmpty()) {
            Column (modifier = Modifier.padding(paddingvalue)){
                Text("No saved quotes")
            }
        } else {
            LazyColumn(
                modifier = Modifier.padding(paddingvalue)
            ) {
                items(savedQuotes.value) { quote ->
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp),
                        shape = RoundedCornerShape(16.dp)
                    ) {
                        Column(modifier = Modifier.padding(16.dp)) {

                            // Quote text
                            Text(
                                text = "“${quote.quote}”",
                                fontSize = 16.sp,
                                fontStyle = FontStyle.Italic
                            )

                            Spacer(modifier = Modifier.height(8.dp))

                            // Author
                            Text(
                                text = "- ${quote.author}",
                                fontSize = 14.sp,
                                fontWeight = FontWeight.Medium
                            )

                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceEvenly
                            ) {

                                Button(
                                    onClick = {
                                        roomViewModel.deleteQuote(quote.quote)
                                    },
                                    colors = ButtonDefaults.buttonColors(
                                        containerColor = Color.Red,
                                        contentColor = Color.White
                                    )) {
                                    Icon(Icons.Default.Delete, contentDescription = "Share")
                                    Spacer(modifier = Modifier.width(8.dp))
                                    Text("Delete")
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}