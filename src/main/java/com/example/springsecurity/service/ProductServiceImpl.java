package com.example.springsecurity.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.springsecurity.model.Category;
import com.example.springsecurity.model.Product;
import com.example.springsecurity.repository.CategoryRepository;
import com.example.springsecurity.repository.ProductRepository;

import jakarta.transaction.Transactional;

@Service
public class ProductServiceImpl implements ProductService {

	@Autowired
	private ProductRepository productRepository;
	
	@Autowired
	private CategoryRepository categoryRepository;
	
	@Override
	public List<Product> getAllProducts() {
		
		return productRepository.findAll();
	}

	@Override
	public Product getSpecificProduct(Long id) {

		return productRepository.findById(id).orElseThrow();
	}

	@Override
	public Product productCreation(Product product) {

		return productRepository.save(product);
	}

	@Override
	public Product specificProductUpdation(Long id, Product product) {
		Product existing_product = productRepository.findById(id).orElseThrow(() -> new RuntimeException("Product not found"));
		
		existing_product.setName(product.getName());
		existing_product.setImgName(product.getImgName());
		existing_product.setPrice(product.getPrice());
		existing_product.setWeight(product.getWeight());
		
		//Handling category association (Unidirectional)
		if(product.getCategory() != null) {
			Category category = categoryRepository.findById(
						product.getCategory().getId()
					).orElseThrow(() -> new RuntimeException("Category not found"));
			
			existing_product.setCategory(category);
		}
		
		return productRepository.save(existing_product);
	}

	@Override
	public String productDeletion(Long id) {
		productRepository.deleteById(id);
		
		return "Product successfully deleted";
	}

	@Override
	public List<Product> getCategoryProducts(Long id) {

		return productRepository.findAllByCategoryId(id);
	}

}
