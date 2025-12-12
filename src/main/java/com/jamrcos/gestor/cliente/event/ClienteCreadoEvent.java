package com.jamrcos.gestor.cliente.event;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * Evento publicado cuando se crea un nuevo cliente.
 * Este evento será consumido por otros servicios para procesos asincrónicos.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ClienteCreadoEvent {

    private String eventId;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm: ss")
    private LocalDateTime timestamp;

    private Long clienteId;
    private String nombre;
    private String apellido;
    private Integer edad;

    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate fechaNacimiento;

    private String eventType;
}