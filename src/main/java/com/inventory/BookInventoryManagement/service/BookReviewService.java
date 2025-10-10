package com.inventory.BookInventoryManagement.service;

import com.inventory.BookInventoryManagement.entity.BookReview;

public interface BookReviewService {
	BookReview getBookReviewByIsbn(String isbn);
	BookReview addBookReview(BookReview bookReview);
	BookReview updateRatingByIsbn(String isbn, Integer rating);
	BookReview updateCommentByIsbn(String isbn, String comment);
}