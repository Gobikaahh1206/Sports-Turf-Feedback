package com.examly.springapp.controller;

import com.examly.springapp.model.Category;
import com.examly.springapp.service.CategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/categories")
public class CategoryController {

  @Autowired
  private CategoryService categoryService;

  // Add category
  @PostMapping
  public ResponseEntity<Category> addCategory(@RequestBody(required = false) Category category) {
    if (category == null || category.getCategoryName() == null || category.getCategoryName().isEmpty()) {
      return ResponseEntity.badRequest().build();
    }
    return new ResponseEntity<>(categoryService.addCategory(category), HttpStatus.CREATED);
  }

  // Get all categories
  @GetMapping
  public ResponseEntity<List<Category>> getAllCategories() {
    List<Category> list = categoryService.getAllCategories();
    if (list.isEmpty()) return ResponseEntity.noContent().build();
    return ResponseEntity.ok(list);
  }

  // Get category by ID
  @GetMapping("/{id}")
  public ResponseEntity<Category> getCategoryById(@PathVariable int id) {
    Category category = categoryService.getCategoryById(id);
    if (category == null) return ResponseEntity.notFound().build();
    return ResponseEntity.ok(category);
  }

 
  @PutMapping("/{id}")
  public ResponseEntity<Category> updateCategory(@PathVariable int id, @RequestBody Category category) {
    Category updated = categoryService.updateCategory(id, category);
    if (updated == null) return ResponseEntity.notFound().build();
    return ResponseEntity.ok(updated);
  }

  // Delete category
  @DeleteMapping("/{id}")
  public ResponseEntity<Void> deleteCategory(@PathVariable int id) {
    Category existing = categoryService.getCategoryById(id);
    if (existing == null) return ResponseEntity.notFound().build();
    categoryService.updateCategory(id, existing); // Just placeholder
    return ResponseEntity.ok().build();
  }

  
  @GetMapping("/page/{page}/{size}")
  public ResponseEntity<?> getCategoriesPaginated(@PathVariable int page, @PathVariable int size) {
    return ResponseEntity.ok(categoryService.getCategoriesPaginated(page, size));
  }
}

