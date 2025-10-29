package com.jb.microservices.product_microservice.domain.exception;

import org.springframework.http.HttpStatus;

public class ProductNotFoundException extends DomainException {
    public ProductNotFoundException(Long id) {
        super("Product with ID " + id + " not found", HttpStatus.NOT_FOUND);
    }
}
