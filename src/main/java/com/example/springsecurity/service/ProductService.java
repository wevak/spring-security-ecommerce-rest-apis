package com.example.springsecurity.service;

import java.util.List;

import com.example.springsecurity.model.Product;

public interface ProductService {
	List<Product> getAllProducts();
	
	Product getSpecificProduct(Long id);
	
	Product productCreation(Product product);
	
	Product specificProductUpdation(Long id, Product product);
	
	String productDeletion(Long id);
	
	List<Product> getCategoryProducts(Long id);
}
