package com.jamrcos.gestor.cliente.service;

import com.jamrcos.gestor.cliente.dto.ClienteRequestDTO;
import com.jamrcos.gestor.cliente.dto.ClienteResponseDTO;
import com.jamrcos.gestor.cliente.dto.MetricasDTO;
import com.jamrcos.gestor.cliente.exception.BusinessException;
import com.jamrcos.gestor.cliente.model.Cliente;
import com.jamrcos.gestor.cliente.repository.ClienteRepository;
import org.junit. jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api. Test;
import org.junit. jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit. jupiter.MockitoExtension;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.*;
import static org.mockito. ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
@DisplayName("Cliente Service Tests")
class ClienteServiceTest {

    @Mock
    private ClienteRepository clienteRepository;

    @InjectMocks
    private ClienteServiceImpl clienteService;

    private ClienteRequestDTO clienteRequestDTO;
    private Cliente cliente;

    @BeforeEach
    void setUp() {
        clienteRequestDTO = ClienteRequestDTO.builder()
                .nombre("Juan")
                .apellido("Pérez")
                .fechaNacimiento(LocalDate.of(1990, 5, 15))
                .build();

        cliente = Cliente.builder()
                .id(1L)
                .nombre("Juan")
                .apellido("Pérez")
                .fechaNacimiento(LocalDate.of(1990, 5, 15))
                .edad(34)
                .build();
    }

    @Test
    @DisplayName("Crear cliente exitosamente")
    void crearCliente_Success() {
        // Arrange
        when(clienteRepository. save(any(Cliente.class))).thenReturn(cliente);

        // Act
        ClienteResponseDTO result = clienteService.crearCliente(clienteRequestDTO);

        // Assert
        assertThat(result).isNotNull();
        assertThat(result.getNombre()).isEqualTo("Juan");
        assertThat(result.getApellido()).isEqualTo("Pérez");
        assertThat(result. getEdad()).isEqualTo(34);
        assertThat(result.getFechaEstimadaFallecimiento()).isEqualTo(LocalDate.of(2065, 5, 15));
        
        verify(clienteRepository, times(1)).save(any(Cliente.class));
    }

    @Test
    @DisplayName("Crear cliente con edad menor a 1 año lanza BusinessException")
    void crearCliente_EdadMenorDeUnAno_ThrowsBusinessException() {
        // Arrange
        ClienteRequestDTO clienteMenor = ClienteRequestDTO.builder()
                .nombre("Bebé")
                .apellido("Test")
                .fechaNacimiento(LocalDate.now().minusMonths(6))
                .build();

        // Act & Assert
        assertThatThrownBy(() -> clienteService.crearCliente(clienteMenor))
                .isInstanceOf(BusinessException.class)
                .hasMessageContaining("al menos 1 año");
        
        verify(clienteRepository, never()).save(any());
    }

    @Test
    @DisplayName("Listar clientes retorna lista correctamente")
    void listarClientes_Success() {
        // Arrange
        Cliente cliente2 = Cliente.builder()
                .id(2L)
                .nombre("María")
                .apellido("González")
                .fechaNacimiento(LocalDate. of(1985, 8, 22))
                .edad(39)
                .build();

        when(clienteRepository.findAll()).thenReturn(Arrays.asList(cliente, cliente2));

        // Act
        List<ClienteResponseDTO> result = clienteService.listarClientes();

        // Assert
        assertThat(result).hasSize(2);
        assertThat(result.get(0).getNombre()).isEqualTo("Juan");
        assertThat(result.get(1).getNombre()).isEqualTo("María");
        
        verify(clienteRepository, times(1)).findAll();
    }

    @Test
    @DisplayName("Obtener métricas calcula correctamente")
    void obtenerMetricas_Success() {
        // Arrange
        List<Integer> edades = Arrays.asList(30, 40, 50);
        when(clienteRepository.findAllEdades()).thenReturn(edades);

        // Act
        MetricasDTO result = clienteService.obtenerMetricas();

        // Assert
        assertThat(result).isNotNull();
        assertThat(result.getPromedioEdad()).isEqualTo(40.0);
        assertThat(result.getDesviacionEstandar()).isGreaterThan(0);
        assertThat(result.getTotalClientes()).isEqualTo(3L);
        
        verify(clienteRepository, times(1)).findAllEdades();
    }

    @Test
    @DisplayName("Obtener métricas sin clientes lanza BusinessException")
    void obtenerMetricas_SinClientes_ThrowsBusinessException() {
        // Arrange
        when(clienteRepository.findAllEdades()).thenReturn(Collections.emptyList());

        // Act & Assert
        assertThatThrownBy(() -> clienteService.obtenerMetricas())
                .isInstanceOf(BusinessException. class)
                .hasMessageContaining("No hay clientes registrados");
        
        verify(clienteRepository, times(1)).findAllEdades();
    }

    @Test
    @DisplayName("Obtener cliente por ID exitosamente")
    void obtenerClientePorId_Success() {
        // Arrange
        when(clienteRepository.findById(1L)).thenReturn(Optional. of(cliente));

        // Act
        ClienteResponseDTO result = clienteService.obtenerClientePorId(1L);

        // Assert
        assertThat(result).isNotNull();
        assertThat(result.getId()).isEqualTo(1L);
        assertThat(result.getNombre()).isEqualTo("Juan");
        
        verify(clienteRepository, times(1)).findById(1L);
    }

    @Test
    @DisplayName("Obtener cliente por ID no encontrado lanza BusinessException")
    void obtenerClientePorId_NoEncontrado_ThrowsBusinessException() {
        // Arrange
        when(clienteRepository. findById(999L)).thenReturn(Optional. empty());

        // Act & Assert
        assertThatThrownBy(() -> clienteService.obtenerClientePorId(999L))
                .isInstanceOf(BusinessException.class)
                .hasMessageContaining("no encontrado");
        
        verify(clienteRepository, times(1)).findById(999L);
    }
}