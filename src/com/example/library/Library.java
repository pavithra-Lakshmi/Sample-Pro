package com.example.library;

import java.time.LocalDate;
import java.util.*;
import java.util.logging.Level;
import java.util.logging.Logger;
import java.util.stream.Collectors;

/**
 * Library acts as a service for book/patron/loan/reservation management.
 * Uses OOP, SOLID and Java collections and logging.
 */
public class Library {
    private static final Logger logger = Logger.getLogger(Library.class.getName());

    private final Map<String, Book> booksByIsbn = new HashMap<>();
    private final Map<String, Patron> patronsById = new HashMap<>();
    private final Map<String, Loan> activeLoansByIsbn = new HashMap<>();
    private final Map<String, Queue<Reservation>> reservationsByIsbn = new HashMap<>();

    private RecommendationStrategy recommendationStrategy;

    public Library() {
        this.recommendationStrategy = new SimpleRecommendationStrategy();
    }

    // Book management
    public void addBook(Book book) {
        booksByIsbn.put(book.getIsbn(), book);
        logger.info("Added " + book);
    }

    public Optional<Book> findByIsbn(String isbn) {
        return Optional.ofNullable(booksByIsbn.get(isbn));
    }

    public List<Book> searchByTitle(String title) {
        String q = title.toLowerCase();
        return booksByIsbn.values().stream()
                .filter(b -> b.getTitle().toLowerCase().contains(q))
                .collect(Collectors.toList());
    }

    public void removeBook(String isbn) {
        booksByIsbn.remove(isbn);
        activeLoansByIsbn.remove(isbn);
        reservationsByIsbn.remove(isbn);
        logger.info("Removed book with ISBN " + isbn);
    }

    // Patron management
    public void addPatron(Patron patron) {
        patronsById.put(patron.getId(), patron);
        logger.info("Added " + patron);
    }

    public Optional<Patron> getPatron(String id) {
        return Optional.ofNullable(patronsById.get(id));
    }

    // Lending: checkout and return
    public boolean checkoutBook(String isbn, String patronId, LocalDate dueDate) {
        if (!booksByIsbn.containsKey(isbn)) {
            logger.warning("Checkout failed: book not found " + isbn);
            return false;
        }
        if (activeLoansByIsbn.containsKey(isbn)) {
            logger.info("Book already loaned; creating reservation instead.");
            reserveBook(isbn, patronId);
            return false;
        }
        Book book = booksByIsbn.get(isbn);
        Patron patron = patronsById.get(patronId);
        if (patron == null) {
            logger.warning("Checkout failed: patron not found " + patronId);
            return false;
        }
        Loan loan = new Loan(book, patron, LocalDate.now(), dueDate);
        activeLoansByIsbn.put(isbn, loan);
        patron.addLoanHistory(loan);
        logger.info("Checked out " + book + " to " + patron);
        return true;
    }

    public boolean returnBook(String isbn) {
        Loan loan = activeLoansByIsbn.remove(isbn);
        if (loan == null) {
            logger.warning("Return failed: not currently on loan " + isbn);
            return false;
        }
        loan.setReturnDate(LocalDate.now());
        logger.info("Returned: " + loan);
        // if there are reservations, notify first patron
        Queue<Reservation> q = reservationsByIsbn.get(isbn);
        if (q != null && !q.isEmpty()) {
            Reservation next = q.poll();
            notifyAvailable(next.getPatron(), loan.getBook());
        }
        return true;
    }

    // Reservation
    public boolean reserveBook(String isbn, String patronId) {
        Book book = booksByIsbn.get(isbn);
        Patron patron = patronsById.get(patronId);
        if (book == null || patron == null) {
            logger.warning("Reservation failed: missing book or patron");
            return false;
        }
        reservationsByIsbn.computeIfAbsent(isbn, k -> new ArrayDeque<>()).offer(new Reservation(book, patron));
        logger.info("Reserved " + book + " for " + patron);
        return true;
    }

    private void notifyAvailable(Patron patron, Book book) {
        // Simple notification via logging (Observer pattern could be extended)
        logger.info("NOTIFICATION: Dear " + patron.getName() + ", the book " + book.getTitle() + " is now available.");
    }

    // Inventory queries
    public List<Book> availableBooks() {
        return booksByIsbn.values().stream()
                .filter(b -> !activeLoansByIsbn.containsKey(b.getIsbn()))
                .collect(Collectors.toList());
    }

    public List<Book> borrowedBooks() {
        return activeLoansByIsbn.values().stream()
                .map(Loan::getBook)
                .collect(Collectors.toList());
    }

    // Recommendations (Strategy pattern)
    public void setRecommendationStrategy(RecommendationStrategy strategy) {
        this.recommendationStrategy = strategy;
    }

    public List<Book> recommendBooksFor(Patron patron) {
        return recommendationStrategy.recommend(patron, new ArrayList<>(booksByIsbn.values()), activeLoansByIsbn);
    }
}
