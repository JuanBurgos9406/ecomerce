package com.jb.microservices.product_microservice.infraestructure.api.dto;

public record ProductRequestDTO(
    String name,
    String description,
    Double price,
    Integer stock,
    String category
) {}
