package com.inventory.BookInventoryManagement.service;

import java.util.List;

import com.inventory.BookInventoryManagement.entity.Reviewer;

public interface ReviewerService {
    Reviewer save(Reviewer reviewer);
    Reviewer getById(Long reviewerId);
    List<Reviewer> getAll();
    Reviewer updateName(Long reviewerId, String name);
    Reviewer updateEmployedBy(Long reviewerId, String employedBy);
    boolean saveReviewerIfNotExists(Reviewer reviewer);
}