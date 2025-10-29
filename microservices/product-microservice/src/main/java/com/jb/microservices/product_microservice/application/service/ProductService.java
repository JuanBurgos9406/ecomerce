package com.jb.microservices.product_microservice.application.service;

import com.jb.microservices.product_microservice.domain.exception.*;
import com.jb.microservices.product_microservice.domain.model.Product;
import com.jb.microservices.product_microservice.infraestructure.api.dto.ProductRequestDTO;
import com.jb.microservices.product_microservice.infraestructure.api.dto.ProductResponseDTO;
import com.jb.microservices.product_microservice.infraestructure.api.mapper.ProductMapper;
import com.jb.microservices.product_microservice.infraestructure.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService implements IProductService {

    private final ProductRepository repository;
    private final ProductMapper mapper;

    public ProductService(ProductRepository repository, ProductMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    @Override
    public ProductResponseDTO create(ProductRequestDTO request) {
        // 1. Validación: Nombre no vacío (lanza 400 Bad Request)
        if (request.name() == null || request.name().isBlank()) {
            throw new InvalidProductDataException("Product name cannot be empty.");
        }

        // 2. Validación de Unicidad (lanza 409 Conflict)
        if (repository.existsByName(request.name())) {
            throw new ProductAlreadyExistsException(request.name());
        }

        // 3. Validar Datos (Lanza 400)
        if (request.price() == null || request.price() <= 0) {
            throw new InvalidProductDataException("Product price must be greater than 0.");
        }

        if (request.stock() == null || request.stock() < 0) {
            throw new InvalidProductDataException("Product stock cannot be negative.");
        }

        // 4. Mapeo y Persistencia
        Product productToSave = mapper.toEntity(request);
        Product savedProduct = repository.save(productToSave);

        return mapper.toResponse(savedProduct);
    }

    @Override
    public ProductResponseDTO findById(Long id) {
        // Lanza 404 Not Found
        Product product = repository.findById(id)
                .orElseThrow(() -> new ProductNotFoundException(id));

        return mapper.toResponse(product);
    }

    @Override
    public List<ProductResponseDTO> findAll() {
        return repository.findAll().stream()
                .map(mapper::toResponse)
                .toList();
    }

    @Override
    public List<ProductResponseDTO> findByCategory(String category) {
        return repository.findByCategory(category).stream()
                .map(mapper::toResponse)
                .toList();
    }

    @Override
    public List<ProductResponseDTO> findActiveProducts() {
        return repository.findByIsActiveTrue().stream()
                .map(mapper::toResponse)
                .toList();
    }

    @Override
    public List<ProductResponseDTO> findByPriceRange(Double minPrice, Double maxPrice) {
        if (minPrice == null || maxPrice == null || minPrice < 0 || maxPrice < 0 || minPrice > maxPrice) {
            throw new InvalidProductDataException("Invalid price range parameters.");
        }
        
        return repository.findByPriceRange(minPrice, maxPrice).stream()
                .map(mapper::toResponse)
                .toList();
    }

    @Override
    public List<ProductResponseDTO> findLowStockProducts(Integer threshold) {
        if (threshold == null || threshold < 0) {
            throw new InvalidProductDataException("Threshold must be a positive number.");
        }
        
        return repository.findLowStockProducts(threshold).stream()
                .map(mapper::toResponse)
                .toList();
    }

    @Override
    public ProductResponseDTO update(Long id, ProductRequestDTO request) {
        // 1. Validar Existencia (Lanza 404)
        Product existingProduct = repository.findById(id)
                .orElseThrow(() -> new ProductNotFoundException(id));

        // 2. Validar Datos (Lanza 400)
        if (request.price() != null && request.price() <= 0) {
            throw new InvalidProductDataException("Product price must be greater than 0.");
        }

        if (request.stock() != null && request.stock() < 0) {
            throw new InvalidProductDataException("Product stock cannot be negative.");
        }

        // 3. Validar unicidad del nombre si se está cambiando
        if (request.name() != null && !request.name().equals(existingProduct.getName())) {
            if (repository.existsByName(request.name())) {
                throw new ProductAlreadyExistsException(request.name());
            }
        }

        // 4. Fusión de Datos y Persistencia
        mapper.updateEntityFromRequest(request, existingProduct);
        Product updatedProduct = repository.save(existingProduct);

        return mapper.toResponse(updatedProduct);
    }

    @Override
    public ProductResponseDTO updateStock(Long id, Integer newStock) {
        if (newStock == null || newStock < 0) {
            throw new InvalidProductDataException("Stock cannot be negative.");
        }

        Product product = repository.findById(id)
                .orElseThrow(() -> new ProductNotFoundException(id));

        product.setStock(newStock);
        Product updatedProduct = repository.save(product);

        return mapper.toResponse(updatedProduct);
    }

    @Override
    public ProductResponseDTO toggleActiveStatus(Long id) {
        Product product = repository.findById(id)
                .orElseThrow(() -> new ProductNotFoundException(id));

        product.setIsActive(!product.getIsActive());
        Product updatedProduct = repository.save(product);

        return mapper.toResponse(updatedProduct);
    }

    @Override
    public void delete(Long id) {
        if (!repository.existsById(id)) {
            throw new ProductNotFoundException(id); // Lanza 404
        }
        repository.deleteById(id);
    }
}
