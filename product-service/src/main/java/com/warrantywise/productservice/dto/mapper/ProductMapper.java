package com.warrantywise.productservice.dto.mapper;

import com.warrantywise.productservice.dto.request.ProductRequest;
import com.warrantywise.productservice.dto.response.ProductResponse;
import com.warrantywise.productservice.entity.Product;
import org.springframework.stereotype.Component;

@Component
public class ProductMapper {

    ProductMapper(){}

    public Product toEntity(ProductRequest request){
        Product product=new Product();
        product.setName(request.getName());
        product.setBrand(request.getBrand());
        product.setCategory(request.getCategory());
        product.setSerialNumber(request.getSerialNumber());
        product.setPurchaseDate(request.getPurchaseDate());
        product.setPurchasePrice(request.getPurchasePrice());

        return product;
    }
    public ProductResponse toResponse(Product product){
        ProductResponse response=new ProductResponse();
        response.setId(product.getId());
        response.setName(product.getName());
        response.setBrand(product.getBrand());
        response.setCategory(product.getCategory());
        response.setSerialNumber(product.getSerialNumber());
        response.setPurchasePrice(product.getPurchasePrice());
        response.setPurchaseDate(product.getPurchaseDate());
        response.setCreatedAt(product.getCreatedAt());

        return response;
    }
}
