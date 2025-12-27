package com.examly.springapp.service;

import com.examly.springapp.model.Category;
import com.examly.springapp.repository.CategoryRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CategoryServiceImpl implements CategoryService {

  @Autowired
  private CategoryRepo categoryRepo;

  @Override
  public Category addCategory(Category category) {
    return categoryRepo.save(category);
  }

  @Override
  public List<Category> getAllCategories() {
    return categoryRepo.findAll();
  }

  @Override
  public Category getCategoryById(int id) {
    return categoryRepo.findById(id).orElse(null);
  }

  @Override
  public Category updateCategory(int id, Category category) {
    Category existing = categoryRepo.findById(id).orElse(null);
    if (existing != null) {
      existing.setCategoryName(category.getCategoryName());
      return categoryRepo.save(existing);
    }
    return null;
  }

  @Override
  public Page<Category> getCategoriesPaginated(int page, int size) {
    return categoryRepo.findAll(PageRequest.of(page, size));
  }
}

