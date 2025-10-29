package com.jb.microservices.customer_microservice.application.service;

import com.jb.microservices.customer_microservice.domain.exception.*;
import com.jb.microservices.customer_microservice.domain.model.Customer;
import com.jb.microservices.customer_microservice.infraestructure.api.dto.CustomerRequestDTO;
import com.jb.microservices.customer_microservice.infraestructure.api.dto.CustomerResponseDTO;
import com.jb.microservices.customer_microservice.infraestructure.api.mapper.CustomerMapper;
import com.jb.microservices.customer_microservice.infraestructure.repository.CustomerRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CustomerService implements ICustomerService {

    private final CustomerRepository repository;
    private final CustomerMapper mapper;

    public CustomerService(CustomerRepository repository, CustomerMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    @Override
    public CustomerResponseDTO create(CustomerRequestDTO request) {

        // 1. Validación: Nombre no vacío (lanza 400 Bad Request)
        if (request.name() == null || request.name().isBlank()) {
            throw new InvalidCustomerDataException("Name cannot be empty.");
        }

        // 2. Validación de Unicidad (lanza 409 Conflict)
        if (repository.existsByEmail(request.email())) {
            throw new CustomerAlreadyExistsException(request.email());
        }

        // 3. Validar Datos (Lanza 400)
        if (request.email() == null || !request.email().contains("@")) {
            throw new InvalidCustomerDataException("Email format is required.");
        }

        // 3. Mapeo y Persistencia
        Customer customerToSave = mapper.toEntity(request);
        Customer savedCustomer = repository.save(customerToSave);

        return mapper.toResponse(savedCustomer);
    }

    @Override
    public CustomerResponseDTO findById(String id) {
        // Lanza 404 Not Found
        Customer customer = repository.findById(id)
                .orElseThrow(() -> new CustomerNotFoundException(id));

        return mapper.toResponse(customer);
    }

    @Override
    public List<CustomerResponseDTO> findAll() {
        return repository.findAll().stream()
                .map(mapper::toResponse)
                .toList(); // Usa el mapper para convertir cada entidad
    }


    @Override
    public CustomerResponseDTO update(String id, CustomerRequestDTO request) {

        // 1. Validar Existencia (Lanza 404)
        Customer existingCustomer = repository.findById(id)
                .orElseThrow(() -> new CustomerNotFoundException(id));

        // 2. Validar Datos (Lanza 400)
        if (request.email() == null || !request.email().contains("@")) {
            throw new InvalidCustomerDataException("Email format is required.");
        }

        // 3. Fusión de Datos y Persistencia
        mapper.updateEntityFromRequest(request, existingCustomer);
        Customer updatedCustomer = repository.save(existingCustomer);

        return mapper.toResponse(updatedCustomer);
    }

    @Override
    public void delete(String id) {
        if (!repository.existsById(id)) {
            throw new CustomerNotFoundException(id); // Lanza 404
        }
        repository.deleteById(id);
    }
}
