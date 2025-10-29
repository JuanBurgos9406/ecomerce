package com.jb.microservices.product_microservice.domain.exception;

import org.springframework.http.HttpStatus;

public class InvalidProductDataException extends DomainException {
    public InvalidProductDataException(String message) {
        super(message, HttpStatus.BAD_REQUEST);
    }
}
