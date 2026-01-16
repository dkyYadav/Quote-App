package com.example.quoteapp.Presentation

import android.content.Context
import android.content.Intent
import android.util.Log
import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import com.example.quoteapp.R
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Share
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.OutlinedTextField
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.example.quoteapp.Model.QuotesDTOItem
import com.example.quoteapp.Navigation.Routes
import com.example.quoteapp.Presentation.ViewModel.QuoteViewModel
import com.example.quoteapp.Presentation.ViewModel.QuoteViewModelFactory
import com.example.quoteapp.Presentation.ViewModel.RoomViewModel
import com.example.quoteapp.Presentation.ViewModel.RoomviewModelFactory

@Composable
fun HomeScreen(navController: NavHostController) {

    val  viewModel: QuoteViewModel = viewModel(
    factory = QuoteViewModelFactory())

    val quotes = viewModel.quotes.collectAsState()
    val loading = viewModel.loading.collectAsState()
    var searchQuery by remember { mutableStateOf("") }


    val DarkBackground = Color(0xFF142038)
    val SearchBackground = Color(0xFF98B8EE)
    val CardBackground = Color(0xFF1B263B)
    val ButtonBlue = Color(0xFF2563EB)

    Scaffold{paddingvalues->

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(paddingvalues)
            .background(DarkBackground)
    ) {
        QuotesTopBar(
            navHostController= navController
        )
        Spacer(modifier = Modifier.height(12.dp))
        // Search Bar
        OutlinedTextField(
            value = searchQuery,
            onValueChange = { searchQuery = it },
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 8.dp),
            placeholder = { Text("Search any Product...",color = Color.White) },
            leadingIcon = {
                Icon(Icons.Default.Search, contentDescription = "Search")
            },
            shape = RoundedCornerShape(8.dp),
            singleLine = true,
            colors = TextFieldDefaults.colors(
                focusedContainerColor = SearchBackground,
                unfocusedContainerColor = SearchBackground,
                focusedTextColor = Color.White,
                unfocusedTextColor = Color.White,
                cursorColor = Color.White,
                focusedIndicatorColor = Color.Transparent,
                unfocusedIndicatorColor = Color.Transparent
            ),
        )
        Spacer(modifier = Modifier.height(8.dp))

        if (loading.value) {
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                CircularProgressIndicator()
            }
        } else {
            LazyColumn {
                items(quotes.value) { quote ->
                    QuoteCard(quote = quote)
                }
            }
          }
        }
    }
}

@Composable
fun QuoteCard(quote: QuotesDTOItem) {


    val context = LocalContext.current

    val roomViewModel: RoomViewModel = viewModel(
        factory = RoomviewModelFactory(context)
    )
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
        shape = RoundedCornerShape(16.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {

            // Quote text
            Text(
                text = "“${quote.q}”",
                fontSize = 16.sp,
                fontStyle = FontStyle.Italic
            )

            Spacer(modifier = Modifier.height(8.dp))

            // Author
            Text(
                text = "- ${quote.a}",
                fontSize = 14.sp,
                fontWeight = FontWeight.Medium
            )

            Spacer(modifier = Modifier.height(8.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {

                Button(
                    onClick = {
                    shearQuote(
                        context = context,
                        quote = quote.q,
                        auther = quote.a
                    )
                },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color.Gray,
                        contentColor = Color.White
                    )) {
                    Icon(Icons.Default.Share, contentDescription = "Share")
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("Share")
                }

                Button(onClick = {
                    Log.d("ROOM_SAVE", "Click UI Button For Save")
                        roomViewModel.saveQuote(
                            q = quote.q,
                            a = quote.a
                        )
                    Toast.makeText(context,"Save SuccessFul", Toast.LENGTH_SHORT).show()
                },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color.DarkGray,
                        contentColor = Color.White
                    )) {
                    Icon(Icons.Default.Favorite, contentDescription = "Save")
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("Save")
                }
            }
        }
    }
}


fun shearQuote(context: Context, quote: String, auther: String) {
    val shearText ="Quote: $quote\n\n- Auther: $auther"

    Log.d("shear", "shear data${quote}, $auther")
    val intent = Intent(Intent.ACTION_SEND).apply {
        type = "text/plain"

        putExtra(Intent.EXTRA_TEXT,shearText)
    }

    context.startActivity(
        Intent.createChooser(intent, "Shear quote via")
    )
}

@Composable
fun QuotesTopBar(navHostController: NavHostController) {

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.Start
    ) {
        Icon(
            imageVector = Icons.Default.Menu,
            contentDescription = null,
            tint = Color.White
        )
        Spacer(modifier = Modifier.width(25.dp))

        Text(
            text = "Quotes App",
            color = Color.White,
            fontSize = 20.sp,
            fontWeight = FontWeight.SemiBold
        )
        Spacer(modifier = Modifier.weight(1f))
        Icon(painter = painterResource(id = R.drawable.ic_savelist),
            contentDescription = null,
            modifier = Modifier
                .clickable(onClick = {
                    navHostController.navigate(Routes.SaveQuotesScreen)
                })
                .size(20.dp)
                , tint = Color.White
                )

    }
}

@Composable
fun SearchBar() {


    val SearchBackground = Color(0xFF98B8EE)

    TextField(
        value = "",
        onValueChange = {},
        placeholder = {
            Text("Search your favorites", color = Color.Gray)
        },
        leadingIcon = {
            Icon(Icons.Default.Search, contentDescription = null)
        },
        shape = RoundedCornerShape(14.dp),
        colors = TextFieldDefaults.colors(
            focusedContainerColor = SearchBackground,
            unfocusedContainerColor = SearchBackground,
            focusedTextColor = Color.White,
            unfocusedTextColor = Color.White,
            cursorColor = Color.White,
            focusedIndicatorColor = Color.Transparent,
            unfocusedIndicatorColor = Color.Transparent
        ),
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp)
    )
}
