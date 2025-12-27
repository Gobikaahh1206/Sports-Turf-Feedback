package com.examly.springapp.repository;

import com.examly.springapp.model.Product;
import com.examly.springapp.model.Category;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface ProductRepo extends JpaRepository<Product, Integer> {
  List<Product> findByCategoryCategoryName(String categoryName);
  List<Product> findByProductName(String productName);
}

