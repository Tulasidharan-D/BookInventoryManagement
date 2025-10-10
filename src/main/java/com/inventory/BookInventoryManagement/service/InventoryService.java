package com.inventory.BookInventoryManagement.service;

import com.inventory.BookInventoryManagement.entity.Inventory;

public interface InventoryService {
	Inventory getInventoryById(Integer inventoryId);
	Inventory addInventory(Inventory inventory);
	Inventory updatePurchasedById(Integer inventoryId, Integer purchased);
}