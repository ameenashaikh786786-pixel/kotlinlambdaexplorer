package com.example.kotlinlambdaexplorer

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

// Data class representing a Book
data class Book(
    val title: String,
    val author: String,
    val genre: String,
    var isFavorite: Boolean = false
) {
    fun toggleFavorite() {
        isFavorite = !isFavorite
    }
}

// Higher-order function with lambda
fun filterBooks(
    books: List<Book>,
    condition: (Book) -> Boolean
): List<Book> {
    return books.filter(condition)
}

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            MaterialTheme {
                Surface(
                    modifier = Modifier.fillMaxSize()
                ) {
                    SmartBookLibraryUI()
                }
            }
        }
    }
}

@Composable
fun SmartBookLibraryUI() {

    // Sample book list
    val books = remember {
        mutableStateListOf(
            Book("Atomic Habits", "James Clear", "Self Help"),
            Book("1984", "George Orwell", "Fiction"),
            Book("Clean Code", "Robert Martin", "Programming"),
            Book("The Alchemist", "Paulo Coelho", "Fiction")
        )
    }

    var showFictionOnly by remember { mutableStateOf(false) }

    // Lambda filter condition
    val filteredBooks = if (showFictionOnly) {
        filterBooks(books) { it.genre == "Fiction" }
    } else {
        books
    }

    Column(modifier = Modifier.padding(16.dp)) {

        Text(
            text = "SmartBook Library",
            style = MaterialTheme.typography.headlineMedium
        )

        Spacer(modifier = Modifier.height(12.dp))

        Button(
            onClick = { showFictionOnly = !showFictionOnly }
        ) {
            Text(
                if (showFictionOnly)
                    "Show All Books"
                else
                    "Show Fiction Only"
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        LazyColumn {

            items(filteredBooks) { book ->

                BookItem(book = book)

            }
        }
    }
}

@Composable
fun BookItem(book: Book) {

    var favorite by remember { mutableStateOf(book.isFavorite) }

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(8.dp)
    ) {

        Column(modifier = Modifier.padding(12.dp)) {

            Text(text = "Title: ${book.title}")
            Text(text = "Author: ${book.author}")
            Text(text = "Genre: ${book.genre}")

            Spacer(modifier = Modifier.height(8.dp))

            Button(
                onClick = {
                    favorite = !favorite
                    book.toggleFavorite()
                }
            ) {
                Text(
                    if (favorite)
                        "Remove Favorite"
                    else
                        "Add Favorite"
                )
            }
        }
    }
}