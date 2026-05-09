package com.microservicios.library.exception;

// Excepción personalizada para recursos no encontrados (HTTP 404)
// Extiende RuntimeException para que sea unchecked (no obliga a capturarla)
public class ResourceNotFoundException extends RuntimeException {

    public ResourceNotFoundException(String message) {
        super(message); // El mensaje se usa en la respuesta JSON del GlobalExceptionHandler
    }
}
