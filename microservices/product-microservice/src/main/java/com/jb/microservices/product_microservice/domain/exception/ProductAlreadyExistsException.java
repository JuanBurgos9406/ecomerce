package com.jb.microservices.product_microservice.domain.exception;

import org.springframework.http.HttpStatus;

public class ProductAlreadyExistsException extends DomainException {
    public ProductAlreadyExistsException(String name) {
        super("Product with name '" + name + "' already exists", HttpStatus.CONFLICT);
    }
}
