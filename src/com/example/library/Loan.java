package com.example.library;

import java.time.LocalDate;
import java.util.Objects;

public class Loan {
    private final Book book;
    private final Patron patron;
    private final LocalDate checkoutDate;
    private LocalDate dueDate;
    private LocalDate returnDate;

    public Loan(Book book, Patron patron, LocalDate checkoutDate, LocalDate dueDate) {
        this.book = Objects.requireNonNull(book);
        this.patron = Objects.requireNonNull(patron);
        this.checkoutDate = checkoutDate;
        this.dueDate = dueDate;
    }

    public Book getBook() { return book; }
    public Patron getPatron() { return patron; }
    public LocalDate getCheckoutDate() { return checkoutDate; }
    public LocalDate getDueDate() { return dueDate; }
    public LocalDate getReturnDate() { return returnDate; }
    public void setDueDate(LocalDate dueDate) { this.dueDate = dueDate; }
    public void setReturnDate(LocalDate returnDate) { this.returnDate = returnDate; }

    @Override
    public String toString() {
        return String.format("Loan[book=%s, patron=%s, checkout=%s, due=%s, returned=%s]",
                book.getIsbn(), patron.getId(), checkoutDate, dueDate, returnDate);
    }
}
