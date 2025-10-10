package com.inventory.BookInventoryManagement.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.inventory.BookInventoryManagement.entity.Inventory;
import com.inventory.BookInventoryManagement.repository.InventoryRepository;
import com.inventory.BookInventoryManagement.service.InventoryService;


@Service
public class InventoryServiceImpl implements InventoryService{
	
	@Autowired
	private InventoryRepository inventoryRepository;

	@Override
	public Inventory getInventoryById(Integer inventoryId) {
		// TODO Auto-generated method stub
		return inventoryRepository.getByInventoryId(inventoryId);
	}

	@Override
	public Inventory addInventory(Inventory inventory) {
		// TODO Auto-generated method stub
		return inventoryRepository.save(inventory);
	}

	@Override
	public Inventory updatePurchasedById(Integer inventoryId, Integer purchased) {
		// TODO Auto-generated method stub
		Inventory inventory = getInventoryById(inventoryId);
		inventory.setPurchased(purchased);
		return inventoryRepository.save(inventory);
	}

}