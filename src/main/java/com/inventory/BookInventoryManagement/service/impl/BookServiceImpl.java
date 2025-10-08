package com.inventory.BookInventoryManagement.service.impl;

import com.inventory.BookInventoryManagement.entity.Book;
import com.inventory.BookInventoryManagement.repository.BookRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class BookServiceImpl {

    @Autowired
    private BookRepository bookRepository;

    // Add new book
    public Book addBook(Book book) {
        return bookRepository.save(book);
    }

    // Get all books
    public List<Book> getAllBooks() {
        return bookRepository.findAll();
    }

    // Get book by ISBN
    public Optional<Book> getBookByIsbn(String isbn) {
        return bookRepository.findById(isbn);
    }

    // Get books by title
    public List<Book> getBooksByTitle(String title) {
        return bookRepository.findByTitle(title);
    }

    // Get books by category
    public List<Book> getBooksByCategory(Integer category) {
        return bookRepository.findByCategory(category);
    }

    // Get books by publisher
    public List<Book> getBooksByPublisher(Integer publisherId) {
        return bookRepository.findByPublisherId(publisherId);
    }

    // Update title
    public Book updateTitle(String isbn, String newTitle) {
        Book book = bookRepository.findById(isbn).orElseThrow();
        book.setTitle(newTitle);
        return bookRepository.save(book);
    }

    // Update description
    public Book updateDescription(String isbn, String newDescription) {
        Book book = bookRepository.findById(isbn).orElseThrow();
        book.setDescription(newDescription);
        return bookRepository.save(book);
    }

    // Update category
    public Book updateCategory(String isbn, Integer newCategory) {
        Book book = bookRepository.findById(isbn).orElseThrow();
        book.setCategory(newCategory);
        return bookRepository.save(book);
    }

    // Update edition
    public Book updateEdition(String isbn, String newEdition) {
        Book book = bookRepository.findById(isbn).orElseThrow();
        book.setEdition(newEdition);
        return bookRepository.save(book);
    }

    // Update publisher
    public Book updatePublisher(String isbn, Integer newPublisherId) {
        Book book = bookRepository.findById(isbn).orElseThrow();
        book.setPublisherId(newPublisherId);
        return bookRepository.save(book);
    }
}