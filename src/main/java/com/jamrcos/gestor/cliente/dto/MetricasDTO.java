package com.jamrcos.gestor.cliente.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * DTO que contiene métricas estadísticas sobre los clientes.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Schema(description = "Métricas estadísticas de los clientes")
public class MetricasDTO {

    @Schema(description = "Promedio de edad de todos los clientes", example = "38.5")
    private Double promedioEdad;

    @Schema(description = "Desviación estándar de las edades", example = "12.3")
    private Double desviacionEstandar;

    @Schema(description = "Cantidad total de clientes registrados", example = "150")
    private Long totalClientes;
}