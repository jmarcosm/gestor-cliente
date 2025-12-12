package com.jamrcos.gestor.cliente.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.jamrcos.gestor.cliente.dto.ClienteRequestDTO;
import com.jamrcos.gestor.cliente.dto.ClienteResponseDTO;
import com.jamrcos.gestor.cliente.dto.MetricasDTO;
import com.jamrcos.gestor.cliente.service.ClienteService;
import com.jamrcos.gestor.cliente.config.JwtAuthenticationFilter;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.FilterType;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;


@WebMvcTest(controllers = ClienteController.class,
    excludeFilters = @ComponentScan.Filter(type = FilterType.ASSIGNABLE_TYPE, classes = JwtAuthenticationFilter.class))
@AutoConfigureMockMvc(addFilters = false)
@DisplayName("Cliente Controller Tests")
class ClienteControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockBean
    private ClienteService clienteService;

    private ClienteRequestDTO clienteRequestDTO;
    private ClienteResponseDTO clienteResponseDTO;

    @BeforeEach
    void setUp() {
        clienteRequestDTO = ClienteRequestDTO. builder()
                .nombre("Juan")
                .apellido("Pérez")
                .fechaNacimiento(LocalDate.of(1990, 5, 15))
                .build();

        clienteResponseDTO = ClienteResponseDTO.builder()
                .id(1L)
                .nombre("Juan")
                .apellido("Pérez")
                .edad(34)
                .fechaNacimiento(LocalDate.of(1990, 5, 15))
                .fechaEstimadaFallecimiento(LocalDate.of(2065, 5, 15))
                .build();
    }

    @Test
    @DisplayName("POST /api/v1/clientes - Crear cliente exitosamente")
    @WithMockUser
    void crearCliente_Success() throws Exception {
        // Arrange
        when(clienteService.crearCliente(any(ClienteRequestDTO.class)))
                .thenReturn(clienteResponseDTO);

        // Act & Assert
        mockMvc.perform(post("/api/v1/clientes")
                        .with(csrf())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(clienteRequestDTO)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.nombre").value("Juan"))
                .andExpect(jsonPath("$.apellido").value("Pérez"))
                .andExpect(jsonPath("$.edad").value(34));
    }

    @Test
    @DisplayName("POST /api/v1/clientes - Validación falla con datos inválidos")
    @WithMockUser
    void crearCliente_ValidationFails() throws Exception {
        // Arrange
        ClienteRequestDTO invalidDTO = ClienteRequestDTO.builder()
                .nombre("")  // Nombre vacío
                .apellido("Pérez")
                .fechaNacimiento(LocalDate.of(1990, 5, 15))
                .build();

        // Act & Assert
        mockMvc.perform(post("/api/v1/clientes")
                        .with(csrf())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(invalidDTO)))
                .andExpect(status().isBadRequest());
    }

    @Test
    @DisplayName("GET /api/v1/clientes - Listar todos los clientes")
    @WithMockUser
    void listarClientes_Success() throws Exception {
        // Arrange
        ClienteResponseDTO cliente2 = ClienteResponseDTO.builder()
                .id(2L)
                .nombre("María")
                .apellido("González")
                .edad(39)
                .fechaNacimiento(LocalDate.of(1985, 8, 22))
                .fechaEstimadaFallecimiento(LocalDate.of(2060, 8, 22))
                .build();

        List<ClienteResponseDTO> clientes = Arrays.asList(clienteResponseDTO, cliente2);
        when(clienteService.listarClientes()).thenReturn(clientes);

        // Act & Assert
        mockMvc.perform(get("/api/v1/clientes"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$").isArray())
                .andExpect(jsonPath("$.length()").value(2))
                .andExpect(jsonPath("$[0].nombre").value("Juan"))
                .andExpect(jsonPath("$[1].nombre").value("María"));
    }

    @Test
    @DisplayName("GET /api/v1/clientes/{id} - Obtener cliente por ID")
    @WithMockUser
    void obtenerCliente_Success() throws Exception {
        // Arrange
        when(clienteService.obtenerClientePorId(1L)).thenReturn(clienteResponseDTO);

        // Act & Assert
        mockMvc.perform(get("/api/v1/clientes/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.nombre").value("Juan"));
    }

    @Test
    @DisplayName("GET /api/v1/clientes/metricas - Obtener métricas")
    @WithMockUser
    void obtenerMetricas_Success() throws Exception {
        // Arrange
        MetricasDTO metricas = MetricasDTO.builder()
                .promedioEdad(38.5)
                .desviacionEstandar(12.3)
                .totalClientes(150L)
                .build();

        when(clienteService.obtenerMetricas()).thenReturn(metricas);

        // Act & Assert
        mockMvc.perform(get("/api/v1/clientes/metricas"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.promedioEdad").value(38.5))
                .andExpect(jsonPath("$.desviacionEstandar").value(12.3))
                .andExpect(jsonPath("$.totalClientes").value(150));
    }
}