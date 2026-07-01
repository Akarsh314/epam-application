package com.app.ecom.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.app.ecom.dto.CartItemRequest;
import com.app.ecom.service.CartService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/cart")
@RequiredArgsConstructor
public class CartController {
	
	private final CartService cartService;
	
	@PostMapping
	public ResponseEntity<String> addToCart(
			@RequestHeader("X-User-ID") String userId,
			@RequestBody CartItemRequest request){
		if(!cartService.addCart(userId, request)) {
			return ResponseEntity.badRequest().body("Product Out of stock or User not found or Product not found");
		}
		return ResponseEntity.status(HttpStatus.CREATED).build();//.body("Product succesfully added to the cart").build();
	}
	
	@DeleteMapping("/items/{productId}")
	public ResponseEntity<Void> removeFromCart(
			@RequestHeader("X-User-ID") String userId,
			@PathVariable Long productId){
		boolean deleted = cartService.deletItemFromCart(userId, productId);
		
		return deleted ? ResponseEntity.noContent().build() : 
			ResponseEntity.notFound().build();
	}
			
}
