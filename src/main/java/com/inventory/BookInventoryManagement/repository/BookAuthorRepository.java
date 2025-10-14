package com.inventory.BookInventoryManagement.repository;


import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.inventory.BookInventoryManagement.entity.BookAuthor;

@Repository
public interface BookAuthorRepository extends JpaRepository<BookAuthor,Long> {
    // Add custom query methods if needed
	List<BookAuthor> findByIdAuthorId(Long authorId);
}