package com.inventory.BookInventoryManagement.controller;

import com.inventory.BookInventoryManagement.entity.BookAuthor;
import com.inventory.BookInventoryManagement.service.BookAuthorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/bookauthor")
public class BookAuthorController {

    @Autowired
    private BookAuthorService bookAuthorService;

    @PostMapping("/add")
    public BookAuthor addAuthor(@RequestBody BookAuthor author) {
        return bookAuthorService.addAuthor(author);
    }

    @GetMapping("/isbn/{isbn}")
    public List<BookAuthor> getAuthorsByIsbn(@PathVariable String isbn) {
        return bookAuthorService.getAuthorsByIsbn(isbn);
    }

    @GetMapping("/all")
    public List<BookAuthor> getAllAuthors() {
        return bookAuthorService.getAllAuthors();
    }
    @DeleteMapping("/delete/{id}")
    public String deleteAuthor(@PathVariable Long id) {
        bookAuthorService.deleteAuthor(id);
        return "Author with ID " + id + " deleted.";
    }
}