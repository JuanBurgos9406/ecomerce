package com.jb.microservices.customer_microservice.infraestructure.api.dto;

public record CustomerResponseDTO(
        String id,
        String name,
        String lastName,
        String phoneNumber,
        String email)
{}