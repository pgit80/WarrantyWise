package com.warrantywise.productservice.controller;

import java.util.ArrayList;
import java.util.List;

import com.warrantywise.productservice.dto.mapper.ProductMapper;
import com.warrantywise.productservice.dto.request.ProductRequest;
import com.warrantywise.productservice.dto.response.ProductResponse;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import com.warrantywise.productservice.entity.Product;
import com.warrantywise.productservice.service.ProductService;

@RequestMapping("/api/v1/products")
@RestController
public class ProductController {

	private final ProductService service;
	private final ProductMapper mapper;
	public ProductController(ProductService service, ProductMapper mapper) {
		this.service=service;
		this.mapper=mapper;
	}

	@GetMapping
	public List<ProductResponse> getAllProducts(){
		List<Product> products = service.getAllProducts();

		return products.stream().map(mapper::toResponse).toList();
	}
	
	@PostMapping
	@ResponseStatus(HttpStatus.CREATED)
	public ProductResponse addProduct(@Valid @RequestBody ProductRequest request) {
		return mapper.toResponse(service.createProduct(mapper.toEntity(request)));
	}
	
	@GetMapping("/{id}")
	public ProductResponse getProductById( @PathVariable Long id) {

		return mapper.toResponse(service.getProductById(id));
	}
	
	@DeleteMapping("/{id}")
	@ResponseStatus(HttpStatus.NO_CONTENT)
	public void deleteProductById( @PathVariable Long id) {
		service.deleteProduct(id);
	}
}
