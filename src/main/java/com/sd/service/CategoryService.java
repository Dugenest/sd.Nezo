package com.sd.service;

import com.sd.data.Category;
import com.sd.repository.CategoryRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CategoryService {

    private final CategoryRepository repository;

    public CategoryService(CategoryRepository repository) {
        this.repository = repository;
    }

    // --- Récupérer toutes les catégories ---
    public List<Category> getAll() {
        return repository.findAll();
    }

    // --- Récupérer une catégorie par ID ---
    public Optional<Category> getCategoryById(Long id) {
        return repository.findById(id);
    }

    // --- Ajouter une catégorie ---
    public Category addCategory(Category category) {
        category.setCreatedAt(java.time.LocalDateTime.now());
        return repository.save(category);
    }

    // --- Mettre à jour une catégorie ---
    public Category updateCategory(Long id, Category category) {
        return repository.findById(id)
                .map(existing -> {
                    existing.setCategory(category.getCategory());
                    existing.setPicture(category.getPicture());
                    existing.setUpdatedAt(java.time.LocalDateTime.now());
                    return repository.save(existing);
                })
                .orElseThrow(() -> new RuntimeException("Category not found"));
    }

    // --- Supprimer une catégorie ---
    public void deleteCategory(Long id) {
        repository.deleteById(id);
    }

    // --- toString() ---
    @Override
    public String toString() {
        return "CategoryService{" +
                "repository=" + repository +
                '}';
    }
}

