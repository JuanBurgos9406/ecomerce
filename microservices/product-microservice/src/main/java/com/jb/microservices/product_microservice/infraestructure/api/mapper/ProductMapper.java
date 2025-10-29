package com.jb.microservices.product_microservice.infraestructure.api.mapper;

import com.jb.microservices.product_microservice.domain.model.Product;
import com.jb.microservices.product_microservice.infraestructure.api.dto.ProductRequestDTO;
import com.jb.microservices.product_microservice.infraestructure.api.dto.ProductResponseDTO;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;

@Mapper(
    componentModel = "spring",
    nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE
)
public interface ProductMapper {

    /**
     * 1. Mapeo de DTO de Request (Entrada HTTP) a Entidad de Dominio
     * Utilizado en los métodos CREATE.
     * Ignora el campo 'id' del request ya que será generado por la base de datos
     * Establece isActive como true por defecto
     */
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "isActive", constant = "true")
    Product toEntity(ProductRequestDTO request);

    /**
     * 2. Mapeo de Entidad de Dominio a DTO de Response (Salida HTTP)
     * Utilizado después de todas las operaciones (CREATE, READ, UPDATE).
     */
    ProductResponseDTO toResponse(Product product);

    /**
     * 3. Mapeo de Actualización (Fundamental para el método UPDATE)
     * Copia los campos del DTO 'request' a la Entidad existente 'product'.
     * La anotación @MappingTarget indica a MapStruct que actualice este objeto,
     * manteniendo su ID de persistencia.
     * Ignora el campo 'id' para evitar sobrescribir el ID existente
     * Ignora el campo 'isActive' para no cambiar el estado activo/inactivo
     */
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "isActive", ignore = true)
    void updateEntityFromRequest(ProductRequestDTO request, @MappingTarget Product product);
}
