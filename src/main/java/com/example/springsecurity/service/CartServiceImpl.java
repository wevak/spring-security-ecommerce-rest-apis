package com.example.springsecurity.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.springsecurity.model.CartItem;
import com.example.springsecurity.repository.CartRepository;

@Service
public class CartServiceImpl implements CartService {
	
	@Autowired
	private CartRepository cartRepository;
	
	@Override
	public List<CartItem> getAllCartProducts() {
		
		return cartRepository.findAll();
	}
	
	@Override
	public List<CartItem> getCurrentUserCartProducts(Long id) {
		
		return cartRepository.findByUserId(id);
	}

	@Override
	public CartItem cartProductAddition(CartItem item) {
		
		return cartRepository.save(item);
	}

	@Override
	public String specificCartItemDeletion(Long id) {
		cartRepository.deleteById(id);
		return "Successfully deleted Cart Item";
	}

	@Override
	public double calculateTotalCartPrice() {
		List<CartItem> items = cartRepository.findAll();
		return items.stream()
					.mapToDouble(item -> item.getProduct().getPrice() * item.getQuantity())
					.sum();
	}

	@Override
	public double calculateUserSpecificCartTotalPrice(Long userid) {
		List<CartItem> items = cartRepository.findByUserId(userid);
		return items.stream()
				.mapToDouble(item -> item.getProduct().getPrice() * item.getQuantity())
				.sum();
	}

}
