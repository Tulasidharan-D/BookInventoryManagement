package com.inventory.BookInventoryManagement.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.inventory.BookInventoryManagement.entity.Reviewer;

@Repository
public interface ReviewerRepository extends JpaRepository<Reviewer, Long> {
    // You can add custom query methods if needed
	boolean existsByNameAndEmployedBy(String name, String employedBy);
}