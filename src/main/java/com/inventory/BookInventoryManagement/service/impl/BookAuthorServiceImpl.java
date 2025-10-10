package com.inventory.BookInventoryManagement.service.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.inventory.BookInventoryManagement.entity.BookAuthor;
import com.inventory.BookInventoryManagement.entity.BookAuthorId;
import com.inventory.BookInventoryManagement.repository.BookAuthorRepository;
import com.inventory.BookInventoryManagement.service.BookAuthorService;

@Service
public class BookAuthorServiceImpl implements BookAuthorService{
	
	@Autowired
	private BookAuthorRepository bookAuthorRepository;
	
	@Override
	public List<BookAuthor> getAllBookAuthor() {
		return bookAuthorRepository.findAll();
	}

	@Override
	public void assignAuthorToBook(String isbn, Long authorId, String primaryAuthorFlag) {
		// TODO Auto-generated method stub

		BookAuthorId id = new BookAuthorId(isbn, authorId);
        BookAuthor bookAuthor = new BookAuthor(id, primaryAuthorFlag);
        bookAuthorRepository.save(bookAuthor);

	}

	@Override
	public void removeAuthorFromBook(String isbn, Long authorId) {
		// TODO Auto-generated method stub
		
	}

}