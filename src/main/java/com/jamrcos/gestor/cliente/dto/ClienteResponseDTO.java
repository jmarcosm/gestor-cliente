package com.jamrcos.gestor.cliente.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger. v3.oas.annotations. media.Schema;
import lombok. AllArgsConstructor;
import lombok.Builder;
import lombok. Data;
import lombok.NoArgsConstructor;

import java. time.LocalDate;

/**
 * DTO para la respuesta con datos completos del cliente.
 * Incluye cálculo de fecha estimada de fallecimiento basada en esperanza de vida.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Schema(description = "Datos completos del cliente con proyecciones")
public class ClienteResponseDTO {

    @Schema(description = "ID único del cliente", example = "1")
    private Long id;

    @Schema(description = "Nombre del cliente", example = "Juan")
    private String nombre;

    @Schema(description = "Apellido del cliente", example = "Pérez")
    private String apellido;

    @Schema(description = "Edad actual del cliente", example = "34")
    private Integer edad;

    @JsonFormat(pattern = "yyyy-MM-dd")
    @Schema(description = "Fecha de nacimiento", example = "1990-05-15")
    private LocalDate fechaNacimiento;

    @JsonFormat(pattern = "yyyy-MM-dd")
    @Schema(description = "Fecha estimada de fallecimiento (esperanza de vida:  75 años)", 
            example = "2065-05-15")
    private LocalDate fechaEstimadaFallecimiento;
}