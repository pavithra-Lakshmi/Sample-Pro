package com.example.library;

/**
 * Simple factory to create Book instances.
 * Demonstrates Factory design pattern.
 */
public class BookFactory {
    public static Book create(String isbn, String title, String author, int year) {
        return new Book(isbn, title, author, year);
    }
}
