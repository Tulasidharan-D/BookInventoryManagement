package com.inventory.BookInventoryManagement.repository;

import com.inventory.BookInventoryManagement.entity.Author;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;


public interface AuthorRepository extends JpaRepository<Author, Long> {

    // Custom query methods
    List<Author> findByFirstName(String firstName);
    List<Author> findByLastName(String lastName);
	
}
