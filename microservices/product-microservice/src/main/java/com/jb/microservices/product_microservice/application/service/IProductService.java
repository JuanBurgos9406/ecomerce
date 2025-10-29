package com.jb.microservices.product_microservice.application.service;

import com.jb.microservices.product_microservice.infraestructure.api.dto.ProductRequestDTO;
import com.jb.microservices.product_microservice.infraestructure.api.dto.ProductResponseDTO;

import java.util.List;

public interface IProductService {

    ProductResponseDTO create(ProductRequestDTO request);

    ProductResponseDTO findById(Long id);

    List<ProductResponseDTO> findAll();

    List<ProductResponseDTO> findByCategory(String category);

    List<ProductResponseDTO> findActiveProducts();

    List<ProductResponseDTO> findByPriceRange(Double minPrice, Double maxPrice);

    List<ProductResponseDTO> findLowStockProducts(Integer threshold);

    ProductResponseDTO update(Long id, ProductRequestDTO request);

    ProductResponseDTO updateStock(Long id, Integer newStock);

    ProductResponseDTO toggleActiveStatus(Long id);

    void delete(Long id);
}
