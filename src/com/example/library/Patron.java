package com.example.library;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class Patron {
    private final String id;
    private String name;
    private final List<Loan> loanHistory = new ArrayList<>();

    public Patron(String id, String name) {
        this.id = Objects.requireNonNull(id);
        this.name = name;
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public List<Loan> getLoanHistory() { return loanHistory; }

    public void addLoanHistory(Loan loan) {
        loanHistory.add(loan);
    }

    @Override
    public String toString() {
        return String.format("Patron[id=%s, name=%s]", id, name);
    }
}
