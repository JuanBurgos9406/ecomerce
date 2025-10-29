package com.jb.microservices.customer_microservice.infraestructure.api.mapper;

import com.jb.microservices.customer_microservice.domain.model.Customer;
import com.jb.microservices.customer_microservice.infraestructure.api.dto.CustomerRequestDTO;
import com.jb.microservices.customer_microservice.infraestructure.api.dto.CustomerResponseDTO;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;

@Mapper(
    componentModel = "spring",
    nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE
)
public interface CustomerMapper {

    /**
     * 1. Mapeo de DTO de Request (Entrada HTTP) a Entidad de Dominio
     * Utilizado en los métodos CREATE.
     * Ignora el campo 'id' del request ya que será generado por MongoDB
     */
    @Mapping(target = "id", ignore = true)
    Customer toEntity(CustomerRequestDTO request);

    /**
     * 2. Mapeo de Entidad de Dominio a DTO de Response (Salida HTTP)
     * Utilizado después de todas las operaciones (CREATE, READ, UPDATE).
     */
    CustomerResponseDTO toResponse(Customer customer);

    /**
     * 3. Mapeo de Actualización (Fundamental para el método UPDATE)
     * Copia los campos del DTO 'request' a la Entidad existente 'customer'.
     * La anotación @MappingTarget indica a MapStruct que actualice este objeto,
     * manteniendo su ID de persistencia.
     * Ignora el campo 'id' para evitar sobrescribir el ID existente
     */
    @Mapping(target = "id", ignore = true)
    void updateEntityFromRequest(CustomerRequestDTO request, @MappingTarget Customer customer);
}
