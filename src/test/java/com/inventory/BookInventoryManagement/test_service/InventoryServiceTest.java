package com.inventory.BookInventoryManagement.test_service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.Test;

import com.inventory.BookInventoryManagement.entity.Inventory;
import com.inventory.BookInventoryManagement.service.InventoryService;

public class InventoryServiceTest {
	
	InventoryService inventoryService = mock(InventoryService.class);
	
	@Test
	void testGetInventoryById() {
		Inventory inventory = new Inventory(1,"123456",10,1);
		when(inventoryService.getInventoryById(1)).thenReturn(inventory);
		
		Inventory result = inventoryService.getInventoryById(1);
		assertEquals("123456", result.getIsbn());
	}
	
	@Test
	void testAddInventory() {
		Inventory inventory = new Inventory(1,"123456",10,1);
		when(inventoryService.addInventory(inventory)).thenReturn(inventory);
		
		Inventory result = inventoryService.addInventory(inventory);
		assertEquals(10, result.getRank());
	}
	
}