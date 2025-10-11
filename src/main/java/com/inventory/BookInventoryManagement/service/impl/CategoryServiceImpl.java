package com.inventory.BookInventoryManagement.service.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.inventory.BookInventoryManagement.entity.Category;
import com.inventory.BookInventoryManagement.repository.CategoryRepository;
import com.inventory.BookInventoryManagement.service.CategoryService;

@Service
public class CategoryServiceImpl implements CategoryService {

    @Autowired
    private CategoryRepository categoryRepository;

    @Override
    public Category save(Category obj) {
        return categoryRepository.save(obj);
    }

    @Override
    public Category getById(Long id) {
        return categoryRepository.findById(id.intValue())
                .orElseThrow(() -> new RuntimeException("Category not found with ID: " + id));
    }

    @Override
    public List<Category> getAll() {
        return categoryRepository.findAll();
    }

    @Override
    public void deleteById(Long id) {
        if (!categoryRepository.existsById(id.intValue())) {
            throw new RuntimeException("Category not found with ID: " + id);
        }
        categoryRepository.deleteById(id.intValue());
    }
}