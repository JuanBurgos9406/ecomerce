package com.jb.microservices.customer_microservice.infraestructure.api;
import com.jb.microservices.customer_microservice.domain.exception.*;
import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;



@RestControllerAdvice
@Slf4j
public class GlobalExceptionHandler {

    public record ErrorResponse(int status, String message) {}

    /**
     * Manejador centralizado para TODAS las excepciones de negocio (4xx/5xx).
     */
    @ExceptionHandler(DomainException.class)
    public ResponseEntity<ErrorResponse> handleDomainException(DomainException ex, HttpServletRequest request) {

        HttpStatus status = ex.getStatus();
        String requestInfo = String.format("%s %s", request.getMethod(), request.getRequestURI());

        // 1. Logear con nivel WARN para 4xx (errores del cliente)
        if (status.is4xxClientError()) {
            // Registramos la URL y el error del cliente. Generalmente, no necesitamos el stack trace completo para 4xx.
            log.warn("CLIENT ERROR (Domain): {} | Status: {} | Message: {}", requestInfo, status.value(), ex.getMessage());

        } else if (status.is5xxServerError()) {
            // 2. Logear con nivel ERROR y Stack Trace completo para 5xx (errores del servidor)
            // Aquí incluimos 'ex' para obtener el stack trace completo y facilitar el debug.
            log.error("SERVER ERROR (Domain): {} | Status: {} | Message: {}", requestInfo, status.value(), ex.getMessage(), ex);
        }

        ErrorResponse errorResponse = new ErrorResponse(status.value(), ex.getMessage());

        return new ResponseEntity<>(errorResponse, status);
    }

    // ----------------------------------------------------------------------

    /**
     * Manejador catch-all para errores inesperados del sistema (siempre 500).
     */
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponse> handleGeneralException(Exception ex, HttpServletRequest request) {

        String requestInfo = String.format("%s %s", request.getMethod(), request.getRequestURI());

        // 3. ERROR CRÍTICO: Siempre logear como ERROR e incluir Stack Trace
        // Esto es esencial para depurar fallos que no mapeaste.
        log.error("UNHANDLED INTERNAL SERVER ERROR: {} | Message: {}", requestInfo, ex.getMessage(), ex);

        HttpStatus status = HttpStatus.INTERNAL_SERVER_ERROR;
        ErrorResponse errorResponse = new ErrorResponse(status.value(), "An unexpected internal error occurred.");

        return new ResponseEntity<>(errorResponse, status);
    }
}