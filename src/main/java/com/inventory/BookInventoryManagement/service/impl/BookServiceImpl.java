package com.inventory.BookInventoryManagement.service.impl;

import com.inventory.BookInventoryManagement.entity.Book;
import com.inventory.BookInventoryManagement.repository.BookRepository;
import com.inventory.BookInventoryManagement.service.BookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BookServiceImpl implements BookService {

    @Autowired
    private BookRepository bookRepository;

    @Override
    public List<Book> getBooks() {
        return bookRepository.findAll();
    }

    @Override
    public Book addBook(Book book) {
        return bookRepository.save(book);
    }

    @Override
    public Book getBookByIsbn(String isbn) {
        return bookRepository.findById(isbn).orElse(null);
    }

    @Override
    public List<Book> getBooksByTitle(String title) {
        return bookRepository.findByTitle(title);
    }

    @Override
    public List<Book> getBooksByCategory(Integer category) {
        return bookRepository.findByCategory(category);
    }

    @Override
    public List<Book> getBooksByPublisherId(Integer publisherId) {
        return bookRepository.findByPublisherId(publisherId);
    }

    @Override
    public Book updateBookTitle(String isbn, String title) {
        Book book = bookRepository.findById(isbn).orElseThrow();
        book.setTitle(title);
        return bookRepository.save(book);
    }

    @Override
    public Book updateBookDescription(String isbn, String description) {
        Book book = bookRepository.findById(isbn).orElseThrow();
        book.setDescription(description);
        return bookRepository.save(book);
    }

    @Override
    public Book updateBookCategory(String isbn, Integer category) {
        Book book = bookRepository.findById(isbn).orElseThrow();
        book.setCategory(category);
        return bookRepository.save(book);
    }

    @Override
    public Book updateBookEdition(String isbn, String edition) {
        Book book = bookRepository.findById(isbn).orElseThrow();
        book.setEdition(edition);
        return bookRepository.save(book);
    }

    @Override
    public Book updateBookPublisher(String isbn, Integer publisherId) {
        Book book = bookRepository.findById(isbn).orElseThrow();
        book.setPublisherId(publisherId);
        return bookRepository.save(book);
    }
}