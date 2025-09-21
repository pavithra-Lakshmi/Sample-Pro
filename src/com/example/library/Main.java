package com.example.library;

import java.time.LocalDate;
import java.util.List;
import java.util.logging.Logger;

/**
 * Demo main application to exercise the library API.
 */
public class Main {
    private static final Logger logger = Logger.getLogger(Main.class.getName());

    public static void main(String[] args) {
        LoggerConfig.configure();

        Library library = new Library();

        Book b1 = BookFactory.create("996-100021", "Core Java", "Josh Bloch", 2018);
        Book b2 = BookFactory.create("982-100022", "Learning Java", "Sar Joy", 2020);
        Book b3 = BookFactory.create("967-100023", "Optimize Code", "Robert Martin", 2008);

        library.addBook(b1);
        library.addBook(b2);
        library.addBook(b3);

        Patron p1 = new Patron("p-0001", "Pavithra");
        Patron p2 = new Patron("p-0002", "Lakshmi");

        library.addPatron(p1);
        library.addPatron(p2);

        // Checkout and return flow
        library.checkoutBook(b1.getIsbn(), p1.getId(), LocalDate.now().plusDays(14));
        library.checkoutBook(b2.getIsbn(), p2.getId(), LocalDate.now().plusDays(7));

        // Try to checkout an already loaned book -> creates reservation
        library.checkoutBook(b1.getIsbn(), p2.getId(), LocalDate.now().plusDays(7));

        // Return book -> should notify reservation
        library.returnBook(b1.getIsbn());

        // Recommendations
        List<Book> recommendedBooksFor = library.recommendBooksFor(p1);
        logger.info("Recommendations for " + p1.getName() + " : " + recommendedBooksFor);

        logger.info("Available books : " + library.availableBooks());
        logger.info("Borrowed books : " + library.borrowedBooks());
    }
}
