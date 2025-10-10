package com.inventory.BookInventoryManagement.service;

import com.inventory.BookInventoryManagement.entity.Category;

public interface CategoryService {
	Category getCategoryByCatId(Integer catId);
	Category addCategory(Category category);
	Category updateCatDescByCatId(Integer catId, String catDesc);
}