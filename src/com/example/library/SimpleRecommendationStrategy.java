package com.example.library;

import java.util.*;
import java.util.stream.Collectors;

/**
 * A trivial recommendation strategy that suggests books by authors
 * that the patron has previously borrowed, or popular available books.
 */
public class SimpleRecommendationStrategy implements RecommendationStrategy {
    @Override
    public List<Book> recommend(Patron patron, List<Book> allBooks, Map<String, Loan> activeLoans) {
        // Find authors patron previously borrowed
        Set<String> authors = patron.getLoanHistory().stream()
                .map(l -> l.getBook().getAuthor())
                .collect(Collectors.toSet());

        // Prefer available books by those authors
        List<Book> byAuthor = allBooks.stream()
                .filter(b -> authors.contains(b.getAuthor()))
                .filter(b -> !activeLoans.containsKey(b.getIsbn()))
                .collect(Collectors.toList());

        // If none, recommend first available books
        if (!byAuthor.isEmpty()) return byAuthor;
        return allBooks.stream()
                .filter(b -> !activeLoans.containsKey(b.getIsbn()))
                .limit(3)
                .collect(Collectors.toList());
    }
}
