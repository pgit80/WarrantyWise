package com.warrantywise.productservice.service;

import java.util.List;

import com.warrantywise.productservice.exception.DuplicateSerialNumberException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.warrantywise.productservice.entity.Product;
import com.warrantywise.productservice.exception.ProductNotFoundException;
import com.warrantywise.productservice.repository.ProductRepository;
import org.springframework.util.StringUtils;

@Service
public class ProductServiceImpl implements ProductService {

	// constructor injection
	private final ProductRepository repo;
	public ProductServiceImpl(ProductRepository repo) {
		this.repo=repo;
	}
	
	@Override
	public Product createProduct(Product product) {
		if (!StringUtils.hasText(product.getSerialNumber())) {
			product.setSerialNumber(null);
		}
		if(StringUtils.hasText(product.getSerialNumber()) && repo.existsBySerialNumber(product.getSerialNumber())){
			throw new DuplicateSerialNumberException(
					"A product with this serial number already exists."
			);
		}
		return repo.save(product);
	}

	@Override
	public Product getProductById(Long productId) {
		// TODO Auto-generated method stub
		return repo.findById(productId).orElseThrow(()->
			new ProductNotFoundException("Product Not Found with This ID: "+productId)
				);
	}

	@Override
	public List<Product> getAllProducts() {
		return repo.findAll();
	}

	@Override
	public void deleteProduct(Long productId) {
		Product productToDelete = repo.findById(productId).orElseThrow(()->
			new ProductNotFoundException("Product Not Found with ID: "+productId
				));
		repo.delete(productToDelete);

	}

}
