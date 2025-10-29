package com.jb.microservices.customer_microservice.application.service;


import com.jb.microservices.customer_microservice.infraestructure.api.dto.CustomerRequestDTO;
import com.jb.microservices.customer_microservice.infraestructure.api.dto.CustomerResponseDTO;

import java.util.List;

public interface ICustomerService {

        CustomerResponseDTO create(CustomerRequestDTO request);

        CustomerResponseDTO findById(String id);

        List<CustomerResponseDTO> findAll();

        CustomerResponseDTO update(String id, CustomerRequestDTO request);

        void delete(String id);
}
