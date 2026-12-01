
package com.example.demo.Controller;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RequestBody;

@RestController
@RequestMapping("/books")
public class BookController {

    @GetMapping
    public String getAllBooks() {
        return "Displaying all books";
    }

    @GetMapping("/{id}")
    public String getBookById(@PathVariable int id) {
        return "Book ID: " + id;
    }

    @GetMapping("/search")
    public String searchBookByAuthor(
            @RequestParam String author) {

        return "Book Author: " + author;
    }

    @PostMapping
    public String addBook(@RequestBody Book book) {
        return "Book added successfully: "
                + book.getTitle();
    }

    @PutMapping("/{id}")
    public String updateBook(
            @PathVariable int id,
            @RequestBody Book book) {

        return "Book updated successfully. ID: " + id
                + ", Title: " + book.getTitle()
                + ", Author: " + book.getAuthor()
                + ", Price: " + book.getPrice();
    }

    @DeleteMapping("/{id}")
    public String deleteBook(@PathVariable int id) {
        return "Book deleted successfully. ID: " + id;
    }
}
