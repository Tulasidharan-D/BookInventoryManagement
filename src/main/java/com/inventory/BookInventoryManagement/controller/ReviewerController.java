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

import com.inventory.BookInventoryManagement.entity.Reviewer;
import com.inventory.BookInventoryManagement.service.ReviewerService;

@RestController
@RequestMapping("/api/reviewer")
public class ReviewerController {

    @Autowired
    private ReviewerService reviewerService;

    @PostMapping("/post")
    public ResponseEntity<Map<String, String>> addReviewer(@RequestBody Reviewer reviewer) {
        boolean isAdded = reviewerService.saveReviewerIfNotExists(reviewer); // Update service method

        Map<String, String> response = new HashMap<>();
        if (isAdded) {
            response.put("code", "POSTSUCCESS");
            response.put("message", "Reviewer added successfully");
            return ResponseEntity.ok(response);
        } else {
            response.put("code", "ADDFAILS");
            response.put("message", "Reviewer already exist");
            return ResponseEntity.status(409).body(response);
        }
    }

    @GetMapping("/{reviewerId}")
    public ResponseEntity<Reviewer> getReviewerById(@PathVariable Long reviewerId) {
        return ResponseEntity.ok(reviewerService.getById(reviewerId));
    }

    @GetMapping
    public ResponseEntity<List<Reviewer>> getAllReviewers() {
        return ResponseEntity.ok(reviewerService.getAll());
    }

    @PutMapping("/update/name/{reviewerId}")
    public ResponseEntity<Reviewer> updateReviewerName(@PathVariable Long reviewerId, @RequestBody String name) {
        return ResponseEntity.ok(reviewerService.updateName(reviewerId, name));
    }

    @PutMapping("/update/employedby/{reviewerId}")
    public ResponseEntity<Reviewer> updateReviewerEmployedBy(@PathVariable Long reviewerId, @RequestBody String employedBy) {
        return ResponseEntity.ok(reviewerService.updateEmployedBy(reviewerId, employedBy));
    }
}