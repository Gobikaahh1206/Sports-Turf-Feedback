package com.examly.springapp.controller;

import com.examly.springapp.model.Product;
import com.examly.springapp.model.Category;
import com.examly.springapp.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/products")
public class ProductController {

  @Autowired
  private ProductService productService;

  // Create a product
  @PostMapping
  public ResponseEntity<Product> addProduct(@RequestBody Product product) {
    Product savedProduct = productService.addProduct(product);
    return new ResponseEntity<>(savedProduct, HttpStatus.CREATED);
  }

  // Get all products
  @GetMapping
  public ResponseEntity<List<Product>> getAllProducts() {
    List<Product> products = productService.getAllProducts();
    if (products.isEmpty()) {
      return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
    return new ResponseEntity<>(products, HttpStatus.OK);
  }
  @GetMapping("/{id}")
  public ResponseEntity<Product> getProductById(@PathVariable int id) {
    Product product = productService.getProductById(id);
    return new ResponseEntity<>(product, HttpStatus.OK);
  }
  @PutMapping("/{id}")
  public ResponseEntity<Product> updateProduct(@PathVariable int id, @RequestBody Product product) {
    Product updatedProduct = productService.updateProduct(id, product);
    return new ResponseEntity<>(updatedProduct, HttpStatus.OK);
  }
  @GetMapping("/category/{categoryName}")
  public ResponseEntity<List<Product>> getProductsByCategory(@PathVariable String categoryName) {
    List<Product> products = productService.getProductsByCategoryName(categoryName);
    if (products.isEmpty()) {
      return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
    return new ResponseEntity<>(products, HttpStatus.OK);
  }

  
  @GetMapping("/name/{productName}")
public ResponseEntity<?> getProductByName(@PathVariable String productName) {
  List<Product> products = productService.getProductByName(productName);
  if (products.isEmpty()) {
    return ResponseEntity.status(HttpStatus.NOT_FOUND)
        .body("No products found with name: " + productName);
  }
  return ResponseEntity.ok(products);
}

}

