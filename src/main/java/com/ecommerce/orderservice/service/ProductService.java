package com.ecommerce.orderservice.service;

import com.ecommerce.orderservice.dto.response.ProductResponseDTO;
import java.util.List;

public interface ProductService {
    ProductResponseDTO getProductById(Long id);
    List<ProductResponseDTO> getAllProducts();
}