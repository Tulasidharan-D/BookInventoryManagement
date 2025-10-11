package com.inventory.BookInventoryManagement.repository;


import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.inventory.BookInventoryManagement.entity.BookCondition;

@Repository
public interface BookConditionRepository extends JpaRepository<BookCondition, Integer> {
    // You can add custom query methods here if needed
	
	boolean existsByRanks(Integer ranks);
	Optional<BookCondition> findByRanks(Integer ranks);
}
