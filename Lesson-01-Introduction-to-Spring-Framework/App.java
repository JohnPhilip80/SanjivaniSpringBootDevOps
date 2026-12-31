
package edu.su.john.library;

import edu.su.john.library.model.Book;

import java.util.Arrays;
import java.util.List;

public class Main {

    public static void main(String[] args) {
        List<Book> books = Arrays.asList(
                new Book(1, "Clean Code", "Robert C. Martin",true),
                new Book(2, "Effective Java", "Joshua Bloch",true),
                new Book(3, "Head First Java", "Kathy Sierra",true));

        System.out.println("=== Library Management System ===");
        for (Book book : books) {
            System.out.println(book);
        }
        System.out.println("Total books: " + books.size());
    }
}
