package com.inventory.BookInventoryManagement.test_service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.Test;

import com.inventory.BookInventoryManagement.entity.Book;
import com.inventory.BookInventoryManagement.service.BookService;

public class BookServiceTest {
	
	BookService bookService = mock(BookService.class);
	
	@Test
	void testAddBook() {
		Book book = new Book("123","Books","Nice Story",4,"1",2);
		when(bookService.addBook(book)).thenReturn(book);
		
		Book result = bookService.addBook(book);
		assertEquals("Books", result.getTitle());
		assertEquals("Nice Story", result.getDescription());
	}
	
	
//	@Test
//	void testBookGettersAndSetters()
//	{	
//		Book book=new Book();
//	 
//	   book.setTitle("Books");
//	   book.setDescription("Nice story");
//	  
//	   assertEquals("Books",book.getTitle());
//	   assertEquals("NiceStory",book.getDescription());
//	}
//	@Test
//	void testBookConstructor() {
//		Book book=new Book(2L,"Sherlock","Detective",4,"1",2);
//		assertAll(
//				()->asser
//	}
	@Test
	void testGetBookByIsbn() {
		Book book = new Book("123","Sherlock","Detective",4,"1",2);
		when(bookService.getBookByIsbn("123")).thenReturn(book);
		
		Book result = bookService.getBookByIsbn("123");
		assertEquals("Sherlock", result.getTitle());
	}
	
	@Test 
	void testUpdateBookTitle(){
		Book book = new Book("123","Sherlock","Detective",4,"1",2);
		when(bookService.updateBookDescription("123","Detective")).thenReturn(book);
		
		Book result = bookService.updateBookDescription("123","Detective");
		assertEquals("Detective", result.getDescription());
	}
}