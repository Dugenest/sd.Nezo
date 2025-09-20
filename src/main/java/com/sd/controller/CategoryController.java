package com.sd.controller;

import com.sd.data.Category;
import com.sd.service.CategoryService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/categories")
public class CategoryController {

    private final CategoryService service;

    public CategoryController(CategoryService service) {
        this.service = service;
    }

    // --- GET all categories ---
    @GetMapping
    public List<Category> getAllCategories() {
        return service.getAll();
    }

    // --- GET category by ID ---
    @GetMapping("/{id}")
    public Category getCategoryById(@PathVariable Long id) {
        return service.getCategoryById(id)
                .orElseThrow(() -> new RuntimeException("Category not found"));
    }

    // --- POST add category ---
    @PostMapping
    public Category addCategory(@RequestBody Category category) {
        return service.addCategory(category);
    }

    // --- PUT update category ---
    @PutMapping("/{id}")
    public Category updateCategory(@PathVariable Long id, @RequestBody Category category) {
        return service.updateCategory(id, category);
    }

    // --- DELETE category ---
    @DeleteMapping("/{id}")
    public void deleteCategory(@PathVariable Long id) {
        service.deleteCategory(id);
    }

    // --- toString() ---
    @Override
    public String toString() {
        return "CategoryController{" +
                "service=" + service +
                '}';
    }
}

