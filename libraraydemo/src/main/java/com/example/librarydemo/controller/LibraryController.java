package com.example.librarydemo.controller;

import com.example.librarydemo.model.Book;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
public class LibraryController {

    // In-memory book list
    List<Book> books = new ArrayList<>();


    // 1. Welcome message
    @GetMapping("/welcome")
    public String welcome() {
        return "Welcome to Online Library System->2400030020-Yadamakanti Navaneeth Reddy";
    }


    // 2. Count total books
    @GetMapping("/count")
    public int getBookCount() {
        return books.size();
    }


    // 3. Return sample price
    @GetMapping("/price")
    public double getPrice() {
        return 499.99;
    }


    // 4. Return list of book titles
    @GetMapping("/books")
    public List<String> getBooks() {

        List<String> titles = new ArrayList<>();

        for (Book book : books) {
            titles.add(book.getTitle());
        }

        return titles;
    }


    // 5. Get book details using PathVariable
    @GetMapping("/books/{id}")
    public Book getBookById(@PathVariable int id) {

        for (Book book : books) {
            if (book.getId() == id) {
                return book;
            }
        }

        return null;
    }


    // 6. Search using request parameter
    @GetMapping("/search")
    public String searchBook(@RequestParam String title) {
        return "Searching for book with title: " + title;
    }


    // 7. Author endpoint
    @GetMapping("/author/{name}")
    public String getAuthor(@PathVariable String name) {
        return "Books written by author: " + name;
    }


    // 8. Add book using POST
    @PostMapping("/addbook")
    public String addBook(@RequestBody Book book) {

        books.add(book);

        return "Book added successfully";
    }


    // 9. View all books
    @GetMapping("/viewbooks")
    public List<Book> viewBooks() {
        return books;
    }


    // Optional: Check all APIs together
    @GetMapping("/testall")
    public Object testAll() {

        List<String> titles = new ArrayList<>();
        for (Book b : books) {
            titles.add(b.getTitle());
        }

        return new Object() {

            public String welcome = "Welcome to Online Library System";
            public int count = books.size();
            public double price = 499.99;
            public List<String> bookTitles = titles;
            public String searchExample = "Searching for book with title: Java";
            public String authorExample = "Books written by author: Ramesh";
            public List<Book> allBooks = books;
        };
    }
}