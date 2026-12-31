
package com.library;

import com.library.model.Book;

import java.util.Arrays;
import java.util.List;

public class App {

    public static void main(String[] args) {
        List<Book> books = Arrays.asList(
                new Book(1, "Clean Code", "Robert C. Martin"),
                new Book(2, "Effective Java", "Joshua Bloch"),
                new Book(3, "Head First Java", "Kathy Sierra"));

        System.out.println("=== Library Management System ===");
        for (Book book : books) {
            System.out.println(book);
        }
        System.out.println("Total books: " + books.size());
    }
}
