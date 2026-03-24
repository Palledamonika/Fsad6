package com.example.demo;

import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
public class LibraryController {

    // In-memory list of books
    private List<Book> bookList = new ArrayList<>();

    // 1. Welcome endpoint
    @GetMapping("/welcome")
    public String welcome() {
        return "Welcome to the Online Library!";
    }

    // 2. Total books count
    @GetMapping("/count")
    public int totalBooks() {
        return bookList.size();
    }

    // 3. Sample book price
    @GetMapping("/price")
    public double samplePrice() {
        return 499.99;
    }

    // 4. List of book titles
    @GetMapping("/books")
    public List<String> bookTitles() {
        List<String> titles = new ArrayList<>();
        for (Book b : bookList) {
            titles.add(b.getTitle());
        }
        return titles;
    }

    // 5. Book details by id
    @GetMapping("/books/{id}")
    public Book bookById(@PathVariable(name = "id") int id) {
        if (id < 1 || id > bookList.size()) {
            return null; // Or throw exception
        }
        return bookList.get(id - 1); // List index starts from 0
    }

    // 6. Search by title
    @GetMapping("/search")
    public String searchBook(@RequestParam(name = "title") String title) {
        for (Book b : bookList) {
            if (b.getTitle().equalsIgnoreCase(title)) {
                return "Book \"" + title + "\" found!";
            }
        }
        return "Book \"" + title + "\" not found.";
    }

    // 7. Author info
    @GetMapping("/author/{name}")
    public String authorInfo(@PathVariable(name = "name") String name) {
        return "Books written by " + name;
    }

    // 8. Add book
    @PostMapping("/addbook")
    public String addBook(@RequestBody Book book) {
        bookList.add(book);
        return "Book \"" + book.getTitle() + "\" added successfully!";
    }

    // 9. View all books
    @GetMapping("/viewbooks")
    public List<Book> viewBooks() {
        return bookList;
    }
}