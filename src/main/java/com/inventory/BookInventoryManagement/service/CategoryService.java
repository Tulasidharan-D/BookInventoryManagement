package com.inventory.BookInventoryManagement.service;

import java.util.List;

import com.inventory.BookInventoryManagement.entity.Category;

public interface CategoryService {
    Category save(Category obj);
    Category getById(Long id);
    List<Category> getAll();
    void deleteById(Long id);
}