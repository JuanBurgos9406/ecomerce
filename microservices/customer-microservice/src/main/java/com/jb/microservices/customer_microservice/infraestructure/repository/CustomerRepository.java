package com.jb.microservices.customer_microservice.infraestructure.repository;

import com.jb.microservices.customer_microservice.domain.model.Customer;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface CustomerRepository extends MongoRepository <Customer, String>{

    boolean existsByEmail(String email);

}
