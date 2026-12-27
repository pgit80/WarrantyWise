package com.warrantywise.productservice.dto.request;

import com.warrantywise.productservice.enums.ProductCategory;
import jakarta.validation.constraints.*;
import org.aspectj.bridge.Message;

import java.math.BigDecimal;
import java.time.LocalDate;

public class ProductRequest {
    @NotBlank(message = "Product name is required")
    @Size(max = 150, message = "Product name can't have less than 3 characters and exceed 150 characters", min = 3)
    private String name;
    @NotBlank(message = "Product Brand should not be null.")
    @Size(max=100, message = "Brand name can't exceed 100 characters")
    private String brand;
    @Size(max = 100, message = "Serial number cannot exceed 100 characters")
    private String serialNumber;
    @NotNull(message = "Please choose a category for your product")
    private ProductCategory category;
    @NotNull(message = "There should be some cost of it")
    @Positive(message = "Price should be positive")
    private BigDecimal purchasePrice;
    @NotNull(message = "Purchase date is required")
    @PastOrPresent(message = "You're not a time traveller")
    private LocalDate purchaseDate;

    // no args constructor
    public ProductRequest(){}

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public String getSerialNumber() {
        return serialNumber;
    }

    public void setSerialNumber(String serialNumber) {
        this.serialNumber = serialNumber;
    }

    public ProductCategory getCategory() {
        return category;
    }

    public void setCategory(ProductCategory category) {
        this.category = category;
    }

    public BigDecimal getPurchasePrice() {
        return purchasePrice;
    }

    public void setPurchasePrice(BigDecimal purchasePrice) {
        this.purchasePrice = purchasePrice;
    }

    public LocalDate getPurchaseDate() {
        return purchaseDate;
    }

    public void setPurchaseDate(LocalDate purchaseDate) {
        this.purchaseDate = purchaseDate;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
