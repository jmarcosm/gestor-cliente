package com.jamrcos.gestor.cliente.exception;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.List;

/**
 * Estructura estándar para respuestas de error de la API.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Schema(description = "Estructura de respuesta de error")
public class ErrorResponse {

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Schema(description = "Timestamp del error", example = "2024-01-15 10:30:45")
    private LocalDateTime timestamp;

    @Schema(description = "Código de estado HTTP", example = "422")
    private int status;

    @Schema(description = "Descripción del código de estado", example = "Unprocessable Entity")
    private String error;

    @Schema(description = "Mensaje descriptivo del error", example = "El cliente debe tener al menos 1 año de edad")
    private String message;

    @Schema(description = "Ruta del endpoint que generó el error", example = "/api/v1/clientes")
    private String path;

    @Schema(description = "Lista de errores de validación (si aplica)")
    private List<String> validationErrors;
}