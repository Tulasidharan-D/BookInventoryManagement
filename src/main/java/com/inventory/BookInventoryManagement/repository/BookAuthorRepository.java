package com.inventory.BookInventoryManagement.repository;

import com.inventory.BookInventoryManagement.entity.BookAuthor;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface BookAuthorRepository extends JpaRepository<BookAuthor, Long> {
    List<BookAuthor> findByIsbn(String isbn);
}