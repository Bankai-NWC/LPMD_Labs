package com.example.lpmd

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.ui.NavDisplay
import com.example.lpmd.navigation.AddBookRoute
import com.example.lpmd.navigation.BookDetailsRoute
import com.example.lpmd.navigation.BookListRoute
import com.example.lpmd.screen.AddBookScreen
import com.example.lpmd.screen.BookDetailsScreen
import com.example.lpmd.screen.BookListScreen
import com.example.lpmd.ui.BookViewModel
import com.example.lpmd.ui.theme.LPMDTheme

@Composable
fun BookTrackerApp(
    bookViewModel: BookViewModel = viewModel(factory = BookViewModel.Factory)
) {
    val uiState by bookViewModel.uiState.collectAsStateWithLifecycle()
    val books = uiState.books
    val backStack = rememberNavBackStack(BookListRoute)

    NavDisplay(
        backStack = backStack,
        onBack = {
            backStack.removeLastOrNull()
        },
        entryProvider = entryProvider {
            entry<BookListRoute> {
                BookListScreen(
                    books = books,
                    isLoading = uiState.isLoading,
                    errorMessage = uiState.errorMessage,
                    onBookClick = { bookId ->
                        backStack.add(BookDetailsRoute(bookId = bookId))
                    },
                    onAddBook = {
                        backStack.add(AddBookRoute)
                    },
                    onRefresh = {
                        bookViewModel.refreshBooks()
                    }
                )
            }

            entry<AddBookRoute> {
                AddBookScreen(
                    onCancel = {
                        backStack.removeLastOrNull()
                    },
                    onAddBook = { title, author, description, isRead ->
                        bookViewModel.addBook(
                            title = title,
                            author = author,
                            description = description,
                            isRead = isRead
                        )
                        backStack.removeLastOrNull()
                    }
                )
            }

            entry<BookDetailsRoute> { route ->
                val book = books.find { it.id == route.bookId }
                BookDetailsScreen(
                    book = book,
                    onBack = {
                        backStack.removeLastOrNull()
                    },
                    onToggleRead = {
                        bookViewModel.toggleBookRead(route.bookId)
                    }
                )
            }
        }
    )
}

@Preview(showBackground = true)
@Composable
fun BookTrackerPreview() {
    LPMDTheme {
        BookTrackerApp()
    }
}