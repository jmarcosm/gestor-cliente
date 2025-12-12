package com.jamrcos.gestor.cliente.controller;

import com.jamrcos.gestor.cliente.dto.ClienteRequestDTO;
import com.jamrcos.gestor.cliente.dto.ClienteResponseDTO;
import com.jamrcos.gestor.cliente.dto.MetricasDTO;
import com.jamrcos.gestor.cliente.exception.ErrorResponse;
import com.jamrcos.gestor.cliente.service.ClienteService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses. ApiResponses;
import io. swagger.v3.oas. annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags. Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j. Slf4j;
import org. springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework. web.bind.annotation.*;

import java.util.List;

/**
 * Controlador REST para la gestión de clientes.
 * 
 * Proporciona endpoints para crear, listar y obtener métricas de clientes.
 * Todos los endpoints requieren autenticación JWT.
 */
@RestController
@RequestMapping("/api/v1/clientes")
@RequiredArgsConstructor
@Slf4j
@Tag(name = "Clientes", description = "API de gestión de clientes")
@SecurityRequirement(name = "bearerAuth")
public class ClienteController {

    private final ClienteService clienteService;

    @PostMapping
    @Operation(summary = "Crear un nuevo cliente", 
               description = "Registra un nuevo cliente en el sistema con nombre, apellido y fecha de nacimiento")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "201", description = "Cliente creado exitosamente",
                     content = @Content(schema = @Schema(implementation = ClienteResponseDTO.class))),
        @ApiResponse(responseCode = "400", description = "Datos de entrada inválidos",
                     content = @Content(schema = @Schema(implementation = ErrorResponse.class))),
        @ApiResponse(responseCode = "401", description = "No autorizado - Token inválido o ausente",
                     content = @Content(schema = @Schema(implementation = ErrorResponse.class))),
        @ApiResponse(responseCode = "422", description = "Error de validación de negocio",
                     content = @Content(schema = @Schema(implementation = ErrorResponse.class))),
        @ApiResponse(responseCode = "500", description = "Error interno del servidor",
                     content = @Content(schema = @Schema(implementation = ErrorResponse.class)))
    })
    public ResponseEntity<ClienteResponseDTO> crearCliente(
            @Valid @RequestBody ClienteRequestDTO clienteDTO) {
        log.info("POST /api/v1/clientes - Creando cliente");
        ClienteResponseDTO response = clienteService.crearCliente(clienteDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping
    @Operation(summary = "Listar todos los clientes", 
               description = "Obtiene la lista completa de clientes con sus datos y proyecciones")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Lista obtenida exitosamente",
                     content = @Content(schema = @Schema(implementation = ClienteResponseDTO.class))),
        @ApiResponse(responseCode = "401", description = "No autorizado - Token inválido o ausente",
                     content = @Content(schema = @Schema(implementation = ErrorResponse.class))),
        @ApiResponse(responseCode = "500", description = "Error interno del servidor",
                     content = @Content(schema = @Schema(implementation = ErrorResponse.class)))
    })
    public ResponseEntity<List<ClienteResponseDTO>> listarClientes() {
        log.info("GET /api/v1/clientes - Listando todos los clientes");
        List<ClienteResponseDTO> clientes = clienteService.listarClientes();
        return ResponseEntity.ok(clientes);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Obtener cliente por ID", 
               description = "Obtiene los datos completos de un cliente específico")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Cliente encontrado",
                     content = @Content(schema = @Schema(implementation = ClienteResponseDTO.class))),
        @ApiResponse(responseCode = "401", description = "No autorizado - Token inválido o ausente",
                     content = @Content(schema = @Schema(implementation = ErrorResponse.class))),
        @ApiResponse(responseCode = "404", description = "Cliente no encontrado",
                     content = @Content(schema = @Schema(implementation = ErrorResponse.class))),
        @ApiResponse(responseCode = "500", description = "Error interno del servidor",
                     content = @Content(schema = @Schema(implementation = ErrorResponse.class)))
    })
    public ResponseEntity<ClienteResponseDTO> obtenerCliente(@PathVariable Long id) {
        log.info("GET /api/v1/clientes/{} - Obteniendo cliente", id);
        ClienteResponseDTO cliente = clienteService.obtenerClientePorId(id);
        return ResponseEntity.ok(cliente);
    }

    @GetMapping("/metricas")
    @Operation(summary = "Obtener métricas de clientes", 
               description = "Calcula y retorna el promedio de edad, desviación estándar y total de clientes")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Métricas calculadas exitosamente",
                     content = @Content(schema = @Schema(implementation = MetricasDTO.class))),
        @ApiResponse(responseCode = "401", description = "No autorizado - Token inválido o ausente",
                     content = @Content(schema = @Schema(implementation = ErrorResponse.class))),
        @ApiResponse(responseCode = "422", description = "No hay datos suficientes para calcular métricas",
                     content = @Content(schema = @Schema(implementation = ErrorResponse.class))),
        @ApiResponse(responseCode = "500", description = "Error interno del servidor",
                     content = @Content(schema = @Schema(implementation = ErrorResponse.class)))
    })
    public ResponseEntity<MetricasDTO> obtenerMetricas() {
        log.info("GET /api/v1/clientes/metricas - Obteniendo métricas");
        MetricasDTO metricas = clienteService.obtenerMetricas();
        return ResponseEntity.ok(metricas);
    }
}