package com.inventory.BookInventoryManagement.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.inventory.BookInventoryManagement.entity.Category;

public interface CategoryRepository extends JpaRepository<Category, Integer>{

	Category getByCatId(Integer catId);

}