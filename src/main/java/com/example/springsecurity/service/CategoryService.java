package com.example.springsecurity.service;

import java.util.List;

import com.example.springsecurity.model.Category;

public interface CategoryService {
	List<Category> getAllCategories();
	
	Category getSpecificCategory(Long id);
	
	Category categoryCreation(Category category);
	
	String specificCategoryDeletion(Long id);
	
	Category specificCategoryUpdation(Long id, Category category);
}
