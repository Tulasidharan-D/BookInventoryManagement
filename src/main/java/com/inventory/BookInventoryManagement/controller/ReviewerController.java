package com.inventory.BookInventoryManagement.controller;

import com.inventory.BookInventoryManagement.entity.Reviewer;
import com.inventory.BookInventoryManagement.repository.ReviewerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/api/reviewer")
public class ReviewerController {

    @Autowired
    private ReviewerRepository reviewerRepository;

    // POST: Add new reviewer
    @PostMapping("/post")
    public ResponseEntity<Map<String, String>> addReviewer(@RequestBody Reviewer reviewer) {
        try {
            boolean exists = reviewerRepository.existsByName(reviewer.getName());

            if (exists) {
                return ResponseEntity.status(HttpStatus.CONFLICT)
                        .body(Map.of("code", "ADDFAILS", "message", "Reviewer already exists"));
            }

            reviewerRepository.save(reviewer);
            return ResponseEntity.ok(Map.of("code", "POSTSUCCESS", "message", "Reviewer added successfully"));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(Map.of("code", "SERVERERROR", "message", "An error occurred: " + e.getMessage()));
        }
    }

    // GET: Get reviewer by ID
    @GetMapping("/employedby/{reviewerId}")
    public ResponseEntity<Reviewer> getReviewerById(@PathVariable Integer reviewerId) {
        Optional<Reviewer> reviewer = reviewerRepository.findById(reviewerId);
        return reviewer.map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.status(HttpStatus.NOT_FOUND).build());
    }

    // PUT: Update name by reviewer ID
    @PutMapping("/name/{reviewerId}")
    public ResponseEntity<Reviewer> updateReviewerName(@PathVariable Integer reviewerId,
                                                       @RequestBody Map<String, String> body) {
        Optional<Reviewer> optionalReviewer = reviewerRepository.findById(reviewerId);
        if (optionalReviewer.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }

        Reviewer reviewer = optionalReviewer.get();
        reviewer.setName(body.get("name"));
        reviewerRepository.save(reviewer);
        return ResponseEntity.ok(reviewer);
    }

    // PUT: Update employedBy by reviewer ID
    @PutMapping("/{reviewerId}")
    public ResponseEntity<Reviewer> updateEmployedBy(@PathVariable Integer reviewerId,
                                                     @RequestBody Map<String, String> body) {
        Optional<Reviewer> optionalReviewer = reviewerRepository.findById(reviewerId);
        if (optionalReviewer.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }

        Reviewer reviewer = optionalReviewer.get();
        reviewer.setEmployedBy(body.get("employedBy"));
        reviewerRepository.save(reviewer);
        return ResponseEntity.ok(reviewer);
    }
}
