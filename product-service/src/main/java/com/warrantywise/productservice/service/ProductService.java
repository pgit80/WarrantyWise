package com.warrantywise.productservice.service;

import java.util.List;

import com.warrantywise.productservice.entity.Product;

public interface ProductService {
	
	Product createProduct(Product product);
	Product getProductById(Long productId);
	List<Product> getAllProducts();
	void deleteProduct(Long productId);
	
}
