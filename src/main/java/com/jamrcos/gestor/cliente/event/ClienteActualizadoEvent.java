package com.jamrcos.gestor.cliente.event;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * Evento publicado cuando se actualiza un cliente.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ClienteActualizadoEvent {

    private String eventId;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime timestamp;

    private Long clienteId;
    private String nombre;
    private String apellido;
    private Integer edad;

    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate fechaNacimiento;

    private String eventType;
    private String modificadoPor;
}