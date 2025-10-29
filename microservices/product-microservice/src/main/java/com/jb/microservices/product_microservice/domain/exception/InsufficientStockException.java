package com.jb.microservices.product_microservice.domain.exception;

import org.springframework.http.HttpStatus;

public class InsufficientStockException extends DomainException {
    public InsufficientStockException(String productName, Integer requested, Integer available) {
        super(String.format("Insufficient stock for product '%s'. Requested: %d, Available: %d", 
                productName, requested, available), HttpStatus.BAD_REQUEST);
    }
}
