package com.inventory.BookInventoryManagement.exception;


@SuppressWarnings("serial")
public class AuthorNotFoundException extends RuntimeException{
	public AuthorNotFoundException(String message) {
        super(message);
    }
}
