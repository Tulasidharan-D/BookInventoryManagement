package com.inventory.BookInventoryManagement.controller;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.inventory.BookInventoryManagement.entity.Author;
import com.inventory.BookInventoryManagement.service.AuthorService;

@RestController
@RequestMapping("/api/author")
public class AuthorController {

    @Autowired
    private AuthorService authorService;

    @GetMapping
    public ResponseEntity<List<Author>> getAuthor() {
        return ResponseEntity.ok(authorService.getAuthors());
    }

    @PostMapping("/post")
    public ResponseEntity<Map<String, String>> addAuthor(@RequestBody Author author) {
        boolean isAdded = authorService.addAuthor(author); // You must update service to return boolean

        Map<String, String> response = new HashMap<>();
        if (isAdded) {
            response.put("code", "POSTSUCCESS");
            response.put("message", "Author added successfully");
            return ResponseEntity.ok(response);
        } else {
            response.put("code", "ADDFAILS");
            response.put("message", "Author already exist");
            return ResponseEntity.status(409).body(response);
        }
    }

    @GetMapping("/{authorId}")
    public ResponseEntity<Author> getAuthorById(@PathVariable Long authorId) {
        return ResponseEntity.ok(authorService.getAuthorById(authorId));
    }

    @GetMapping("/firstname/{firstName}")
    public ResponseEntity<List<Author>> getAuthorsByFirstName(@PathVariable String firstName) {
        return ResponseEntity.ok(authorService.getAuthorByFirstName(firstName));
    }

    @GetMapping("/lastname/{lastName}")
    public ResponseEntity<List<Author>> getAuthorsByLastName(@PathVariable String lastName) {
        return ResponseEntity.ok(authorService.getAuthorByLastName(lastName));
    }

    @PutMapping("/update/firstName/{authorId}")
    public ResponseEntity<Author> updateFirstName(@PathVariable Long authorId, @RequestBody String firstName) {
        return ResponseEntity.ok(authorService.updateAuthorFirstName(authorId, firstName));
    }

    @PutMapping("/update/lastName/{authorId}")
    public ResponseEntity<Author> updateLastName(@PathVariable Long authorId, @RequestBody String lastName) {
        return ResponseEntity.ok(authorService.updateAuthorLastName(authorId, lastName));
    }

//     //Uncomment if needed
//     @GetMapping("/books/{authorId}")
//     public ResponseEntity<List<Author>> getBooksByAuthorId(@PathVariable Long authorId){
//         return ResponseEntity.ok(authorService.getBookByAuthorId(authorId));
//     }
}