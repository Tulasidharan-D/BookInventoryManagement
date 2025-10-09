package com.inventory.BookInventoryManagement.service.impl;

import com.inventory.BookInventoryManagement.entity.Reviewer;
import com.inventory.BookInventoryManagement.repository.ReviewerRepository;
import com.inventory.BookInventoryManagement.service.ReviewerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ReviewerServiceImpl implements ReviewerService {

    @Autowired
    private ReviewerRepository reviewerRepository;

    @Override
    public Reviewer addReviewer(Reviewer reviewer) {
        if (reviewerRepository.existsByName(reviewer.getName())) {
            throw new RuntimeException("Reviewer already exists");
        }
        return reviewerRepository.save(reviewer);
    }

    @Override
    public List<Reviewer> getAllReviewers() {
        return reviewerRepository.findAll();
    }

    @Override
    public Reviewer getReviewerById(Integer id) {
        return reviewerRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Reviewer not found"));
    }

    @Override
    public Reviewer updateReviewerName(Integer id, String name) {
        Reviewer reviewer = getReviewerById(id);
        reviewer.setName(name);
        return reviewerRepository.save(reviewer);
    }

    @Override
    public Reviewer updateEmployedBy(Integer id, String employedBy) {
        Reviewer reviewer = getReviewerById(id);
        reviewer.setEmployedBy(employedBy);
        return reviewerRepository.save(reviewer);
    }
}