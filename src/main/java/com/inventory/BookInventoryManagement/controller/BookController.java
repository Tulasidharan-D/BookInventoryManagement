package com.inventory.BookInventoryManagement.controller;

import com.inventory.BookInventoryManagement.entity.Book;
import com.inventory.BookInventoryManagement.service.BookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/book")
public class BookController {

    @Autowired
    private BookService bookService;

    // ✅ Add a new book
    @PostMapping("/post")
    public Book addBook(@RequestBody Book book) {
        return bookService.addBook(book);
    }

    // ✅ Get all books
    @GetMapping("/books")
    public List<Book> getAllBooks() {
        return bookService.getBooks();
    }

    // ✅ Get book by ISBN
    @GetMapping("/{isbn}")
    public Optional<Book> getBookByIsbn(@PathVariable String isbn) {
        return Optional.ofNullable(bookService.getBookByIsbn(isbn));
    }

    // ✅ Get books by title
    @GetMapping("/title/{title}")
    public List<Book> getBooksByTitle(@PathVariable String title) {
        return bookService.getBooksByTitle(title);
    }

    // ✅ Get books by category
    @GetMapping("/category/{category}")
    public List<Book> getBooksByCategory(@PathVariable Integer category) {
        return bookService.getBooksByCategory(category);
    }

    // ✅ Get books by publisher
    @GetMapping("/publisher/{publisherId}")
    public List<Book> getBooksByPublisherId(@PathVariable Integer publisherId) {
        return bookService.getBooksByPublisherId(publisherId);
    }

    // ✅ Update title
    @PutMapping("/update/title/{isbn}")
    public Book updateBookTitle(@PathVariable String isbn, @RequestBody String newTitle) {
        return bookService.updateBookTitle(isbn, newTitle);
    }

    // ✅ Update description
    @PutMapping("/update/description/{isbn}")
    public Book updateBookDescription(@PathVariable String isbn, @RequestBody String newDescription) {
        return bookService.updateBookDescription(isbn, newDescription);
    }

    // ✅ Update category
    @PutMapping("/update/category/{isbn}")
    public Book updateBookCategory(@PathVariable String isbn, @RequestBody Integer newCategory) {
        return bookService.updateBookCategory(isbn, newCategory);
    }

    // ✅ Update edition
    @PutMapping("/update/edition/{isbn}")
    public Book updateBookEdition(@PathVariable String isbn, @RequestBody String newEdition) {
        return bookService.updateBookEdition(isbn, newEdition);
    }

    // ✅ Update publisher
    @PutMapping("/update/publisher/{isbn}")
    public Book updateBookPublisher(@PathVariable String isbn, @RequestBody Integer newPublisherId) {
        return bookService.updateBookPublisher(isbn, newPublisherId);
    }
}