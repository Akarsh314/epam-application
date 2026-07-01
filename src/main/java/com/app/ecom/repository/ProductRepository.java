package com.app.ecom.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.app.ecom.model.Product;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long>{

	List<Product> findByActiveTrue();
	
	@Query("SELECT p from Products p where p.active = TRUE and p.stockQuantity > 0 AND LOWER(p.name) like Lower(CONCAT('%', :keyword, '%'))")
	List<Product> searchProduct(String keyword);
}
