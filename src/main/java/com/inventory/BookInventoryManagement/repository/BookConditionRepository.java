package com.inventory.BookInventoryManagement.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.inventory.BookInventoryManagement.entity.BookCondition;

public interface BookConditionRepository extends JpaRepository<BookCondition, Integer>{

	BookCondition getByRanks(Integer ranks);

}