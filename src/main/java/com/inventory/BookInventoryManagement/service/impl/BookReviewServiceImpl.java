package com.inventory.BookInventoryManagement.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.inventory.BookInventoryManagement.entity.BookReview;
import com.inventory.BookInventoryManagement.repository.BookReviewRepository;
import com.inventory.BookInventoryManagement.service.BookReviewService;

@Service
public class BookReviewServiceImpl implements BookReviewService{
	
	@Autowired
	private BookReviewRepository bookReviewRepository;

	@Override
	public BookReview getBookReviewByIsbn(String isbn) {
		// TODO Auto-generated method stub
		return bookReviewRepository.getByIsbn(isbn);
	}

	@Override
	public BookReview addBookReview(BookReview bookReview) {
		// TODO Auto-generated method stub
		return bookReviewRepository.save(bookReview);
	}

	@Override
	public BookReview updateRatingByIsbn(String isbn, Integer rating) {
		// TODO Auto-generated method stub
		BookReview bookReview = getBookReviewByIsbn(isbn);
		bookReview.setRating(rating);
		return bookReviewRepository.save(bookReview);
	}

	@Override
	public BookReview updateCommentByIsbn(String isbn, String comment) {
		// TODO Auto-generated method stub
		BookReview bookReview = getBookReviewByIsbn(isbn);
		bookReview.setComment(comment);
		return bookReviewRepository.save(bookReview);
	}

}