package com.jamrcos.gestor.cliente.dto;

import io.swagger. v3.oas.annotations. media.Schema;
import lombok. AllArgsConstructor;
import lombok.Builder;
import lombok. Data;
import lombok.NoArgsConstructor;

/**
 * DTO para la respuesta de autenticación con token JWT.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Schema(description = "Respuesta de autenticación con token JWT")
public class AuthResponseDTO {

    @Schema(description = "Token JWT para autenticación", 
            example = "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9...")
    private String token;

    @Schema(description = "Tipo de token", example = "Bearer")
    private String type;

    @Schema(description = "Nombre de usuario autenticado", example = "admin")
    private String username;
}