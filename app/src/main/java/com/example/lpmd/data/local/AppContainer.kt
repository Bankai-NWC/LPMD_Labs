package com.example.lpmd.data

import android.content.Context
import androidx.room3.Room
import androidx.sqlite.driver.AndroidSQLiteDriver
import com.example.lpmd.data.local.AppDatabase

class AppContainer(context: Context) {
    private val database = Room.databaseBuilder<AppDatabase>(
        context = context.applicationContext,
        name = "book_tracker.db"
    )
        .setDriver(AndroidSQLiteDriver())
        .build()

    val bookRepository = BookRepository(
        bookDao = database.bookDao()
    )
}