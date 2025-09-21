package com.example.library;

import java.time.LocalDate;
import java.util.Objects;

public class Reservation {
    private final Book book;
    private final Patron patron;
    private final LocalDate reservedAt;

    public Reservation(Book book, Patron patron) {
        this.book = Objects.requireNonNull(book);
        this.patron = Objects.requireNonNull(patron);
        this.reservedAt = LocalDate.now();
    }

    public Book getBook() { return book; }
    public Patron getPatron() { return patron; }
    public LocalDate getReservedAt() { return reservedAt; }

    @Override
    public String toString() {
        return String.format("Reservation[book=%s, patron=%s, at=%s]", book.getIsbn(), patron.getId(), reservedAt);
    }
}
