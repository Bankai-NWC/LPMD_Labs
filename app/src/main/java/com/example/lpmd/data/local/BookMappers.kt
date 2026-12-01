package com.example.lpmd.data

import com.example.lpmd.data.local.BookEntity
import com.example.lpmd.model.Book

fun BookEntity.toBook(): Book = Book(
    id = id,
    title = title,
    author = author,
    description = description,
    isRead = isRead
)

fun Book.toEntity(): BookEntity = BookEntity(
    id = id,
    title = title,
    author = author,
    description = description,
    isRead = isRead
)