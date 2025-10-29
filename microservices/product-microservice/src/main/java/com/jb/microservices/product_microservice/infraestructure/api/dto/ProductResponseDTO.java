package com.jb.microservices.product_microservice.infraestructure.api.dto;

public record ProductResponseDTO(
    Long id,
    String name,
    String description,
    Double price,
    Integer stock,
    String category,
    Boolean isActive
) {}
