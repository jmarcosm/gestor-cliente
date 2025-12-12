package com.jamrcos.gestor.cliente.dto;

import io.swagger. v3.oas.annotations. media.Schema;
import jakarta. validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * DTO para autenticación de usuarios.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Credenciales de autenticación")
public class AuthRequestDTO {

    @NotBlank(message = "El usuario es obligatorio")
    @Schema(description = "Nombre de usuario", example = "admin")
    private String username;

    @NotBlank(message = "La contraseña es obligatoria")
    @Schema(description = "Contraseña", example = "admin123")
    private String password;
}