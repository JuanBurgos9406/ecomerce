package com.jb.microservices.customer_microservice.domain.exception;

import org.springframework.http.HttpStatus;

public class InvalidCustomerDataException extends DomainException {

    public InvalidCustomerDataException(String message) {
        super(message, HttpStatus.CONFLICT);
    }
}
