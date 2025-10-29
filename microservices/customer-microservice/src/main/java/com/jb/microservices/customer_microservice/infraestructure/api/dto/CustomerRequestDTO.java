package com.jb.microservices.customer_microservice.infraestructure.api.dto;

public record CustomerRequestDTO(
    String name,
    String lastName,
    String phoneNumber,
    String email)
{}
