package com.jamrcos.gestor.cliente.exception;

/**
 * Excepción personalizada para errores de lógica de negocio. 
 * Genera respuestas HTTP 422 (Unprocessable Entity).
 */
public class BusinessException extends RuntimeException {
    
    public BusinessException(String message) {
        super(message);
    }
    
    public BusinessException(String message, Throwable cause) {
        super(message, cause);
    }
}