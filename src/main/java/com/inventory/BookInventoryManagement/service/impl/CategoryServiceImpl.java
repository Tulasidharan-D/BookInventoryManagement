package com.inventory.BookInventoryManagement.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.inventory.BookInventoryManagement.entity.Category;
import com.inventory.BookInventoryManagement.repository.CategoryRepository;
import com.inventory.BookInventoryManagement.service.CategoryService;

@Service
public class CategoryServiceImpl implements CategoryService{
	
	@Autowired
	private CategoryRepository categoryRepository;

	@Override
	public Category getCategoryByCatId(Integer catId) {
		// TODO Auto-generated method stub
		return categoryRepository.getByCatId(catId);
	}

	@Override
	public Category addCategory(Category category) {
		// TODO Auto-generated method stub
		return categoryRepository.save(category);
	}

	@Override
	public Category updateCatDescByCatId(Integer catId, String catDesc) {
		// TODO Auto-generated method stub
		Category category = getCategoryByCatId(catId);
		category.setCatDescription(catDesc);
		return categoryRepository.save(category);
	}

}