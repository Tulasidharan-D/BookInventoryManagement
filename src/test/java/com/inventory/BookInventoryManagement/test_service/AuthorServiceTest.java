package com.inventory.BookInventoryManagement.test_service;
 
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;
 
import java.util.Optional;
 
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
 
import com.inventory.BookInventoryManagement.entity.Author;
import com.inventory.BookInventoryManagement.exception.AuthorNotFoundException;
import com.inventory.BookInventoryManagement.repository.AuthorRepository;
import com.inventory.BookInventoryManagement.service.impl.AuthorServiceImpl;
 
@ExtendWith(MockitoExtension.class)
public class AuthorServiceTest {
 
    @InjectMocks
    private AuthorServiceImpl authorService; // Implementation class
 
    @Mock
    private AuthorRepository authorRepository;
 

 
    @Test
    void testGetAuthorById() {
        Author author = new Author(1L, "John", "Smith", "Y");
        when(authorRepository.findById(1L)).thenReturn(Optional.of(author));
 
        Author result = authorService.getAuthorById(1L);
        assertEquals("Smith", result.getLastName());
    }
 
    @Test
    void testUpdateAuthorLastName() {
        Author existingAuthor = new Author(2L, "Carly", "OldName", "Y");
        when(authorRepository.findById(2L)).thenReturn(Optional.of(existingAuthor));
        when(authorRepository.save(existingAuthor)).thenReturn(existingAuthor);
 
        Author result = authorService.updateAuthorLastName(2L, "Hampson");
        assertEquals("Hampson", result.getLastName());
        assertEquals("Carly", result.getFirstName());
    }
 
    @Test
    void testGetAuthorByIdThrowsException() {
        when(authorRepository.findById(1L)).thenReturn(Optional.empty());
 
        assertThrows(AuthorNotFoundException.class, () -> authorService.getAuthorById(1L));
    }
}