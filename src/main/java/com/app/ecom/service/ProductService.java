package com.app.ecom.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.app.ecom.dto.ProductRequest;
import com.app.ecom.dto.ProductResponse;
import com.app.ecom.model.Product;
import com.app.ecom.repository.ProductRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ProductService {
	private final ProductRepository productRepository;

	public ProductResponse createProduct(ProductRequest productRequest) {
		// TODO Auto-generated method stub
		Product product = new Product();
		updateProductFromProductRequest(product, productRequest);
		Product savedProduct = productRepository.save(product);
		return mapToProductReponse(savedProduct);
	}

	private ProductResponse mapToProductReponse(Product savedProduct) {
		// TODO Auto-generated method stub
		ProductResponse response = new ProductResponse();
		response.setId(savedProduct.getId());
		response.setActive(savedProduct.getActive());
		response.setCategory(savedProduct.getCategory());
		response.setDescription(savedProduct.getDescription());
		response.setImageUrl(savedProduct.getImageUrl());
		response.setName(savedProduct.getName());
		response.setPrice(savedProduct.getPrice());
		response.setStockQuantity(savedProduct.getStockQuantity());
		return response;
	}

	private void updateProductFromProductRequest(Product product, ProductRequest productRequest) {
		// TODO Auto-generated method stub
//		product.setActive(true); as default is Active
		product.setCategory(productRequest.getCategory());
		product.setDescription(productRequest.getDescription());
		product.setImageUrl(productRequest.getImageUrl());
		product.setName(productRequest.getName());
		product.setPrice(productRequest.getPrice());
		product.setStockQuantity(productRequest.getStockQuantity());		
	}

	public Optional<ProductResponse> updateProduct(Long id, ProductRequest productRequest) {
		// TODO Auto-generated method stub
		return productRepository.findById(id)
				.map(existingProduct -> {
					updateProductFromProductRequest(existingProduct, productRequest);
					Product product = productRepository.save(existingProduct);
					return mapToProductReponse(product);
				});
//		using below would not return valid response so using optional
//				.orElseThrow(() -> new RuntimeException("Product not found : " + id));
				
	}

	public List<ProductResponse> getAllProducts() {
		// TODO Auto-generated method stub
		return productRepository.findByActiveTrue()
				.stream()
				.map(this::mapToProductReponse)
				.toList();
//		return null;
	}

	public boolean deleteProduct(Long id) {
		// TODO Auto-generated method stub
		return productRepository.findById(id)
				.map(product ->{
					product.setActive(false);
					productRepository.save(product);
					return true;
				})
				.orElse(false);
//		Product product = productRepository.findById(id)
//				.orElseThrow(() -> new RuntimeException("Product not found"));
//		product.setActive(false);
//		productRepository.save(product);
	}

	public List<ProductResponse> searchProducts(String keyWord) {
		// TODO Auto-generated method stub
		return productRepository.searchProduct(keyWord)
				.stream()
				.map(this::mapToProductReponse)
				.toList();
	}


}
