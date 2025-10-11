package com.inventory.BookInventoryManagement.test_service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.Test;

import com.inventory.BookInventoryManagement.entity.Author;
import com.inventory.BookInventoryManagement.service.AuthorService;

public class AuthorServiceTest {
	
	AuthorService authorService = mock(AuthorService.class);
	
	
	@Test
	void testGetAuthorById() {
		Author author = new Author(1L, "John", "Smith", "Y");
		when(authorService.getAuthorById(1L)).thenReturn(author);
		
		Author result = authorService.getAuthorById(1L);
		assertEquals("Smith", result.getLastName());
	}
	
	@Test
	void testUpdateAuthorLastName() {
		Author updatedAuthor = new Author(2L, "Carly", "Hampson", "Y");
		when(authorService.updateAuthorLastName(2L, "Hampson")).thenReturn(updatedAuthor);

		Author result = authorService.updateAuthorLastName(2L, "Hampson");
		assertNotNull(result);
		assertEquals("Hampson", result.getLastName());
		assertEquals("Carly", result.getFirstName());

	}
}