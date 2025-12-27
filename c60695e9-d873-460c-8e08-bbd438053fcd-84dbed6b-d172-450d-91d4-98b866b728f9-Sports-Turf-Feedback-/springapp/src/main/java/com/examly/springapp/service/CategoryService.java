package com.examly.springapp.service;

import java.util.List;
import com.examly.springapp.model.Category;
import org.springframework.data.domain.Page;

public interface CategoryService {
  Category addCategory(Category category);
  List<Category> getAllCategories();
  Category getCategoryById(int id);
  Category updateCategory(int id, Category category);
  Page<Category> getCategoriesPaginated(int page, int size);
}

