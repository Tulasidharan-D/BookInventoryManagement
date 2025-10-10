package com.inventory.BookInventoryManagement.service;

import java.util.List;

import com.inventory.BookInventoryManagement.entity.BookAuthor;

public interface BookAuthorService {
	public void assignAuthorToBook(String isbn, Long authorId, String primaryAuthorFlag);
	public void removeAuthorFromBook(String isbn, Long authorId);
	List<BookAuthor> getAllBookAuthor();
}