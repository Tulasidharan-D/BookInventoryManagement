package com.inventory.BookInventoryManagement.service;

import com.inventory.BookInventoryManagement.entity.Book;
import java.util.List;

public interface BookService {
    List<Book> getBooks();
    Book addBook(Book book);
    Book getBookByIsbn(String isbn);
    List<Book> getBooksByTitle(String title);
    List<Book> getBooksByCategory(Integer category);
    List<Book> getBooksByPublisherId(Integer publisherId);
    Book updateBookTitle(String isbn, String title);
    Book updateBookDescription(String isbn, String description);
    Book updateBookCategory(String isbn, Integer category);
    Book updateBookEdition(String isbn, String edition);
    Book updateBookPublisher(String isbn, Integer publisherId);
}