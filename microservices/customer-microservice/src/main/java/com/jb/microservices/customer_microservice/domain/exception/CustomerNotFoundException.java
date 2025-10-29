package com.jb.microservices.customer_microservice.domain.exception;

import org.springframework.http.HttpStatus;

public class CustomerNotFoundException extends DomainException {

    public CustomerNotFoundException(String id) {
        super("Customer with ID " + id + " not found.", HttpStatus.NOT_FOUND);
    }
}
