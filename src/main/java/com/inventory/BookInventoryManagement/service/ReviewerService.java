package com.inventory.BookInventoryManagement.service;

import com.inventory.BookInventoryManagement.entity.Reviewer;

import java.util.List;

public interface ReviewerService {
    Reviewer addReviewer(Reviewer reviewer);
    List<Reviewer> getAllReviewers();
    Reviewer getReviewerById(Integer id);
    Reviewer updateReviewerName(Integer id, String name);
    Reviewer updateEmployedBy(Integer id, String employedBy);
}
