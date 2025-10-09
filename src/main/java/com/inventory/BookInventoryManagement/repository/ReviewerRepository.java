package com.inventory.BookInventoryManagement.repository;

import com.inventory.BookInventoryManagement.entity.Reviewer;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ReviewerRepository extends JpaRepository<Reviewer, Integer> {
    boolean existsByName(String name);
}
