package com.example.library;

import java.util.List;
import java.util.Map;

public interface RecommendationStrategy {
    /**
     * Recommend books for a patron.
     * @param patron the patron
     * @param allBooks list of all books in library
     * @param activeLoans active loans keyed by ISBN
     * @return list of recommendations
     */
    List<Book> recommend(Patron patron, List<Book> allBooks, Map<String, Loan> activeLoans);
}
