package com.example.springsecurity.controller;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.springsecurity.dto.CustomUserDetails;
import com.example.springsecurity.model.CartItem;
import com.example.springsecurity.model.User;
import com.example.springsecurity.service.CartService;

import io.jsonwebtoken.Jwt;

@CrossOrigin(origins = "http://localhost:3000")
@RestController
@RequestMapping("/user")
public class UserController {
	@Autowired
	private CartService cartService;
	
	@GetMapping("/cart")
	public ResponseEntity<?> getCartItems() {
		return ResponseEntity.ok(cartService.getAllCartProducts());
	}
	
	@GetMapping("/user-cart")
	public ResponseEntity<?> currentUserCartItems(@AuthenticationPrincipal CustomUserDetails userDetails) {
		return ResponseEntity.ok(cartService.getCurrentUserCartProducts(userDetails.getUserId()));
//		return ResponseEntity.ok(cartService.getAllCartProducts());
	}
	
	@GetMapping("/cart/total-price")
	public ResponseEntity<?> getCartTotalPrice() {
		return ResponseEntity.ok(cartService.calculateTotalCartPrice());
	}
	
	@GetMapping("/cart/user-total-price")
	public ResponseEntity<?> getUserSpecificCartTotalPrice(@AuthenticationPrincipal CustomUserDetails userDetails) {
		
		return ResponseEntity.ok(cartService.calculateUserSpecificCartTotalPrice(userDetails.getUserId()));
	}
	
	@PostMapping("/cart/add")
	public ResponseEntity<?> addingCartItem(@AuthenticationPrincipal CustomUserDetails userDetails, @RequestBody CartItem cartItem) {
		User user = new User();
		user.setId(userDetails.getUserId());
		
		cartItem.setQuantity(1L);
		cartItem.setUser(user);
		
		return ResponseEntity.ok(cartService.cartProductAddition(cartItem));
	}
	
	@DeleteMapping("/cart/delete/{id}")
	public ResponseEntity<?> removingCartItem(@PathVariable Long id) {
		return ResponseEntity.ok(cartService.specificCartItemDeletion(id));
	}
}
