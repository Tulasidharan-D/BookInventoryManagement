package com.inventory.BookInventoryManagement.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.inventory.BookInventoryManagement.entity.BookReview;

public interface BookReviewRepository extends JpaRepository<BookReview, String> {

	BookReview getByIsbn(String isbn);

}