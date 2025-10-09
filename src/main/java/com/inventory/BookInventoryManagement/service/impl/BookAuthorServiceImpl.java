package com.inventory.BookInventoryManagement.service.impl;

import com.inventory.BookInventoryManagement.entity.BookAuthor;
import com.inventory.BookInventoryManagement.repository.BookAuthorRepository;
import com.inventory.BookInventoryManagement.service.BookAuthorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BookAuthorServiceImpl implements BookAuthorService {

    @Autowired
    private BookAuthorRepository bookAuthorRepository;

    @Override
    public BookAuthor addAuthor(BookAuthor author) {
        return bookAuthorRepository.save(author);
    }

    @Override
    public List<BookAuthor> getAuthorsByIsbn(String isbn) {
        return bookAuthorRepository.findByIsbn(isbn);
    }

    @Override
    public List<BookAuthor> getAllAuthors() {
        return bookAuthorRepository.findAll();
    }

    @Override
    public void deleteAuthor(Long id) {
        bookAuthorRepository.deleteById(id);
    }
}