package com.warrantywise.productservice.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.warrantywise.productservice.entity.Product;

public interface ProductRepository extends JpaRepository<Product, Long> {

    boolean existsBySerialNumber(String serialNumber);
}
