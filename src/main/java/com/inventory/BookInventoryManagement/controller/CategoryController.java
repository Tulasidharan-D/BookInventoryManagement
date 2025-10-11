package com.inventory.BookInventoryManagement.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.inventory.BookInventoryManagement.entity.Category;
import com.inventory.BookInventoryManagement.service.CategoryService;

@RestController
@RequestMapping("/api/category")
public class CategoryController {

    @Autowired
    private CategoryService categoryService;

    @PostMapping("/post")
    public ResponseEntity<Category> addCategory(@RequestBody Category category) {
        Category saved = categoryService.save(category);
        return ResponseEntity.ok(saved);
    }

    @GetMapping("/{catId}")
    public ResponseEntity<Category> getCategoryById(@PathVariable Long catId) {
        Category category = categoryService.getById(catId);
        return ResponseEntity.ok(category);
    }

    @PutMapping("/update/description/{catId}")
    public ResponseEntity<Category> updateCategoryDescription(@PathVariable Long catId, @RequestBody Category updatedCategory) {
        Category category = categoryService.getById(catId);
        category.setCatDescription(updatedCategory.getCatDescription());
        return ResponseEntity.ok(categoryService.save(category));
    }

    @GetMapping
    public ResponseEntity<List<Category>> getAllCategories() {
        return ResponseEntity.ok(categoryService.getAll());
    }

    @DeleteMapping("/{catId}")
    public ResponseEntity<Void> deleteCategory(@PathVariable Long catId) {
        categoryService.deleteById(catId);
        return ResponseEntity.noContent().build();
    }
}