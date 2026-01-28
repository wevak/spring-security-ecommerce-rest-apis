package com.example.springsecurity.service;

import java.util.List;

import com.example.springsecurity.model.CartItem;

public interface CartService {
	List<CartItem> getAllCartProducts();
	
	List<CartItem> getCurrentUserCartProducts(Long id);
	
	CartItem cartProductAddition(CartItem item);
	
	String specificCartItemDeletion(Long id);
	
	double calculateTotalCartPrice();
	
	double calculateUserSpecificCartTotalPrice(Long userid);
}
