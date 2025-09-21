# Library Management System - Java (Low-Level Design)

## Overview
This is a small, self-contained Java project demonstrating a Library Management System to satisfy the assignment requirements:
- Use OOP concepts (encapsulation, abstraction, inheritance where appropriate).
- Apply SOLID principles.
- Implement design patterns (Factory, Strategy; Observer-like notification via logging).
- Use Java Collections and `java.util.logging`.

## Features
- Book management: add/search/remove books.
- Patron management: add patrons and track loan history.
- Lending: checkout and return.
- Reservation system when a book is already loaned.
- Simple recommendation strategy (Strategy pattern).
- Logging for important events.

## Project structure
`src/com/example/library/` contains:
- `Book.java`, `Patron.java`, `Loan.java`, `Reservation.java`
- `Library.java` (main service)
- `BookFactory.java` (Factory pattern)
- `RecommendationStrategy.java` + `SimpleRecommendationStrategy.java` (Strategy pattern)
- `LoggerConfig.java` (logging setup)
- `Main.java` (demo runner)

## How to build & run
1. Ensure you have JDK 11+ installed.
2. Run Main method directly

## Class diagram
```
package com.example.library {
  class Book
  class Patron
  class Loan
  class Reservation
  class Library
  interface RecommendationStrategy
  class SimpleRecommendationStrategy
  class BookFactory

  Library "1" -- "*" Book : manages
  Library "1" -- "*" Patron : manages
  Library "1" -- "*" Loan : activeLoansByIsbn
  Loan --> Book
  Loan --> Patron
  Reservation --> Book
  Reservation --> Patron
  Library ..> RecommendationStrategy
  SimpleRecommendationStrategy ..|> RecommendationStrategy
  BookFactory ..> Book
}
```


## Extensibility ideas
- Persist to database, add DTOs, REST API.
- Improve recommendation algorithm (collaborative filtering).
