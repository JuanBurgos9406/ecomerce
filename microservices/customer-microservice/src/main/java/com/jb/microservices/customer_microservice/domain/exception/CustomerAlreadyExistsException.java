package com.jb.microservices.customer_microservice.domain.exception;

import org.springframework.http.HttpStatus;

public class CustomerAlreadyExistsException extends DomainException {

    public CustomerAlreadyExistsException(String email) {
        super("Customer with email " + email + " already exists.", HttpStatus.CONFLICT);
    }
}
