package com.inventory.BookInventoryManagement.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.inventory.BookInventoryManagement.entity.BookReview;
 
 
@Repository
public interface BookReviewRepository extends JpaRepository<BookReview, Long> {
    BookReview findByIsbn(String isbn);
    boolean existsByIsbn(String isbn);
    
}