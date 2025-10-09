package com.inventory.BookInventoryManagement.service;

import com.inventory.BookInventoryManagement.entity.BookAuthor;

import java.util.List;

public interface BookAuthorService {
    BookAuthor addAuthor(BookAuthor author);
    List<BookAuthor> getAuthorsByIsbn(String isbn);
    List<BookAuthor> getAllAuthors();
    void deleteAuthor(Long id);
}