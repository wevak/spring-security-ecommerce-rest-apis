package com.example.springsecurity.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.springsecurity.dto.ProductRequestDTO;
import com.example.springsecurity.model.Category;
import com.example.springsecurity.model.Product;
import com.example.springsecurity.service.CategoryService;
import com.example.springsecurity.service.ProductService;

@CrossOrigin(origins = "http://localhost:3000")
@RestController
@RequestMapping("/admin")
public class AdminController {
	
	@Autowired
	private CategoryService categoryService;
	
	@Autowired
	private ProductService productService;
	
	/**
	 * Category Routes
	 */
	
	@GetMapping("/categories/list")
	public ResponseEntity<?> getAllCategories() {
		try {
			return ResponseEntity.ok(categoryService.getAllCategories());
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body(null);
		}
	}
	
	@PostMapping("/category/new")
	public ResponseEntity<?> saveCategory(@RequestBody Category category) {
		try {
			return ResponseEntity.ok(categoryService.categoryCreation(category));
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body(null);
		}
	}
	
	@GetMapping("/category/get/{id}")
	public ResponseEntity<?> getSpecificCategory(@PathVariable Long id) {
		return ResponseEntity.ok(categoryService.getSpecificCategory(id));
	}
	
	@PutMapping("/category/update/{id}")
	public ResponseEntity<?> categoryUpdation(@RequestBody Category category, @PathVariable Long id) {
		try {
			return ResponseEntity.ok(categoryService.specificCategoryUpdation(id, category));
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body(null);
		}
	}
	
	@DeleteMapping("/category/delete/{id}")
	public ResponseEntity<?> specificCategoryDeletion(@PathVariable Long id) {
		try {
			return ResponseEntity.ok(categoryService.specificCategoryDeletion(id));
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body(null);
		}
	}
	
	/**
	 * Product Routes
	 */
	@GetMapping("/products/list")
	public ResponseEntity<?> getProductsList() {
		return ResponseEntity.ok(productService.getAllProducts());
	}
	
	@PostMapping("/product/add")
	public ResponseEntity<?> addingProduct(@RequestBody ProductRequestDTO product) {
		Category category = categoryService.getSpecificCategory(product.getCategoryId());
		
		Product p = new Product();
		p.setName(product.getName());
		p.setPrice(product.getPrice());
		p.setWeight(product.getWeight());
		p.setImgName(product.getImgName());
		p.setCategory(category);
		
		return ResponseEntity.ok(productService.productCreation(p));
	}
	
	@GetMapping("/product/get/{id}")
	public ResponseEntity<?> getSpecificProduct(@PathVariable Long id) {
		return ResponseEntity.ok(productService.getSpecificProduct(id));
	}
	
	@PutMapping("/product/updation/{id}")
	public ResponseEntity<?> productUpdation(@PathVariable Long id, @RequestBody Product product) {
		return ResponseEntity.ok(productService.specificProductUpdation(id, product));
	}
	
	@DeleteMapping("/product/delete/{id}")
	public ResponseEntity<?> deletingProduct(@PathVariable Long id) {
		return ResponseEntity.ok(productService.productDeletion(id));
	}
	
	@GetMapping("/products/category/{id}")
	public ResponseEntity<?> getCategoryProducts(@PathVariable Long id) {
		return ResponseEntity.ok(productService.getCategoryProducts(id));
	}
}
