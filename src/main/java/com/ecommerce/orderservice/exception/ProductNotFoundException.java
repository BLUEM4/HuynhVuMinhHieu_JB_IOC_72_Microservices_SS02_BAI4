package com.ecommerce.orderservice.exception;

public class ProductNotFoundException extends RuntimeException {
    public ProductNotFoundException(Long productId) {
        super("Không tìm thấy sản phẩm với id: " + productId);
    }
}