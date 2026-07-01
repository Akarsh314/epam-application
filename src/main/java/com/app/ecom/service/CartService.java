package com.app.ecom.service;

import java.math.BigDecimal;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.app.ecom.dto.CartItemRequest;
import com.app.ecom.model.CartItem;
import com.app.ecom.model.Product;
import com.app.ecom.model.User;
import com.app.ecom.repository.CartItemRepository;
import com.app.ecom.repository.ProductRepository;
import com.app.ecom.repository.UserRepository;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
@Transactional
public class CartService {
	private final ProductRepository productRepository;
	private final CartItemRepository cartItemRepository;
	private final UserRepository userRepository;

	public boolean addCart(String userId, CartItemRequest request) {
		// TODO Auto-generated method stub
//		1. check if product exists
//		2. if quanityt present
		Optional<Product> productOpt = productRepository.findById(request.getProductId());
		if(productOpt.isEmpty()) {
			return false;
		}
		Product product = productOpt.get();
		
		if(product.getStockQuantity() < request.getQuantity()) {
			return false;
		}
		
		Optional<User> userOpt = userRepository.findById(Long.valueOf(userId));
		if(userOpt.isEmpty()) {
			return false;
		}
		
		User user = userOpt.get();
		
		CartItem existingCartItem = cartItemRepository.findByUserAndProduct(user, product);
		if(existingCartItem != null) {
//			Update the quantity
			existingCartItem.setQuantity(request.getQuantity() + existingCartItem.getQuantity());
			existingCartItem.setPrice(product.getPrice().multiply(BigDecimal.valueOf(existingCartItem.getQuantity())));
			cartItemRepository.save(existingCartItem);
		} else {
			CartItem cartItem = new CartItem();
			cartItem.setUser(user);
			cartItem.setProduct(product);
			cartItem.setQuantity(request.getQuantity());
			cartItem.setPrice(product.getPrice().multiply(BigDecimal.valueOf(request.getQuantity())));
			cartItemRepository.save(cartItem);
		}
		
		return true;
	}

	public boolean deletItemFromCart(String userId, Long productId) {
		// TODO Auto-generated method stub
		Optional<Product> productOpt = productRepository.findById(productId);
//		if(productOpt.isEmpty()) {
//			return false;
//		}
		
		Optional<User> userOpt = userRepository.findById(Long.valueOf(userId));
//		if(userOpt.isEmpty()) {
//			return false;
//		}
		
//		userOpt.flatMap(user ->
//			productOpt.map(product ->{
//				cartItemRepository.deleteByUserAndProduct(user, product);
//				return true;	
//			})
//		);
		
		if(productOpt.isPresent() && userOpt.isPresent()) {
			cartItemRepository.deleteByUserAndProduct(userOpt.get(), productOpt.get());
			return true;
		}
		
		return false;
	}

}
