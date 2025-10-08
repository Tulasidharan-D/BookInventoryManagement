package com.inventory.BookInventoryManagement.repository;

import com.inventory.BookInventoryManagement.entity.Book;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface BookRepository extends JpaRepository<Book, String> {
    List<Book> findByTitle(String title);
    List<Book> findByCategory(Integer category);
    List<Book> findByPublisherId(Integer publisherId);
}