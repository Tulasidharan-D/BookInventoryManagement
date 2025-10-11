package com.inventory.BookInventoryManagement.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.inventory.BookInventoryManagement.entity.Inventory;

public interface InventoryRepository extends JpaRepository<Inventory, Long> {
    List<Inventory> findByIsbn(String isbn); // This will return one Inventory record
}