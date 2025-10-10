package com.inventory.BookInventoryManagement.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.inventory.BookInventoryManagement.entity.Reviewer;

public interface ReviewerRepository extends JpaRepository<Reviewer, Integer> {

	Reviewer getByReviewerId(Integer reviewerId);

}