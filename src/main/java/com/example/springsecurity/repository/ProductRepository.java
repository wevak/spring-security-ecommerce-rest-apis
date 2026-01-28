package com.example.springsecurity.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.springsecurity.model.Product;

public interface ProductRepository extends JpaRepository<Product, Long> {
	List<Product> findAllByCategoryId(Long categoryId);
}
