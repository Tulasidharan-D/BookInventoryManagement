package com.inventory.BookInventoryManagement.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.inventory.BookInventoryManagement.entity.Inventory;

public interface InventoryRepository extends JpaRepository<Inventory, Integer>{

	Inventory getByInventoryId(Integer inventoryId);

}