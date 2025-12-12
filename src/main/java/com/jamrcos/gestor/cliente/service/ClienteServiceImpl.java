package com.jamrcos.gestor.cliente.service;

import com.jamrcos.gestor.cliente.dto.ClienteRequestDTO;
import com.jamrcos.gestor.cliente.dto.ClienteResponseDTO;
import com.jamrcos.gestor.cliente.dto.MetricasDTO;
import com.jamrcos.gestor.cliente.event.ClienteCreadoEvent;
import com.jamrcos.gestor.cliente.exception.BusinessException;
import com.jamrcos.gestor.cliente.model.Cliente;
import com.jamrcos.gestor.cliente.publisher.EventPublisher;
import com.jamrcos.gestor.cliente.repository.ClienteRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java. util.List;
import java. util.UUID;
import java.util.stream. Collectors;

/**
 * Implementación del servicio de gestión de clientes.
 *
 * Proporciona lógica de negocio para crear clientes, calcular métricas
 * y proyecciones basadas en esperanza de vida.
 *
 * Integrado con Event-Driven Architecture usando Kafka.
 */
@Service
@RequiredArgsConstructor
@Slf4j
public class ClienteServiceImpl implements ClienteService {

    private final ClienteRepository clienteRepository;
    private final EventPublisher eventPublisher;

    // Esperanza de vida promedio en años (configurable)
    private static final int ESPERANZA_VIDA = 75;

    @Override
    @Transactional
    public ClienteResponseDTO crearCliente(ClienteRequestDTO clienteDTO) {
        log.info("Creando nuevo cliente: {} {}", clienteDTO.getNombre(), clienteDTO.getApellido());

        // Validación de negocio:  edad mínima
        if (clienteDTO.getFechaNacimiento().isAfter(LocalDate.now().minusYears(1))) {
            throw new BusinessException("El cliente debe tener al menos 1 año de edad");
        }

        Cliente cliente = Cliente.builder()
                .nombre(clienteDTO.getNombre())
                .apellido(clienteDTO.getApellido())
                .fechaNacimiento(clienteDTO.getFechaNacimiento())
                .build();

        cliente. calcularEdad();
        Cliente clienteGuardado = clienteRepository.save(cliente);

        log.info("Cliente creado exitosamente con ID: {}", clienteGuardado.getId());

        // Publicar evento de cliente creado en Kafka
        publicarEventoClienteCreado(clienteGuardado);

        return convertirAResponseDTO(clienteGuardado);
    }

    @Override
    @Transactional(readOnly = true)
    public List<ClienteResponseDTO> listarClientes() {
        log.info("Listando todos los clientes");
        List<Cliente> clientes = clienteRepository.findAll();
        return clientes.stream()
                .map(this::convertirAResponseDTO)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public MetricasDTO obtenerMetricas() {
        log.info("Calculando métricas de clientes");

        List<Integer> edades = clienteRepository.findAllEdades();

        if (edades.isEmpty()) {
            throw new BusinessException("No hay clientes registrados para calcular métricas");
        }

        // Calcular promedio
        double promedio = edades. stream()
                .mapToInt(Integer::intValue)
                .average()
                .orElse(0.0);

        // Calcular desviación estándar
        double varianza = edades.stream()
                .mapToDouble(edad -> Math.pow(edad - promedio, 2))
                .average()
                .orElse(0.0);

        double desviacionEstandar = Math.sqrt(varianza);

        log.info("Métricas calculadas:  promedio={}, desviación={}", promedio, desviacionEstandar);

        return MetricasDTO.builder()
                .promedioEdad(Math.round(promedio * 100.0) / 100.0)
                .desviacionEstandar(Math.round(desviacionEstandar * 100.0) / 100.0)
                .totalClientes((long) edades.size())
                .build();
    }

    @Override
    @Transactional(readOnly = true)
    public ClienteResponseDTO obtenerClientePorId(Long id) {
        log.info("Buscando cliente con ID: {}", id);
        Cliente cliente = clienteRepository.findById(id)
                .orElseThrow(() -> new BusinessException("Cliente no encontrado con ID: " + id));
        return convertirAResponseDTO(cliente);
    }

    /**
     * Publica un evento de cliente creado en Kafka.
     */
    private void publicarEventoClienteCreado(Cliente cliente) {
        try {
            ClienteCreadoEvent event = ClienteCreadoEvent.builder()
                    .eventId(UUID.randomUUID().toString())
                    .timestamp(LocalDateTime.now())
                    .clienteId(cliente. getId())
                    .nombre(cliente.getNombre())
                    .apellido(cliente.getApellido())
                    .edad(cliente.getEdad())
                    .fechaNacimiento(cliente.getFechaNacimiento())
                    . eventType("CLIENTE_CREADO")
                    .build();

            eventPublisher.publishClienteCreadoEvent(event);
            log.info("Evento CLIENTE_CREADO publicado para ID: {}", cliente.getId());

        } catch (Exception e) {
            // Log error pero no fallar la transacción principal
            log.error("Error al publicar evento CLIENTE_CREADO para ID: {}", cliente. getId(), e);
        }
    }

    /**
     * Convierte una entidad Cliente a ClienteResponseDTO.
     * Calcula la fecha estimada de fallecimiento basada en esperanza de vida.
     *
     * @param cliente Entidad del cliente
     * @return DTO con datos completos y proyecciones
     */
    private ClienteResponseDTO convertirAResponseDTO(Cliente cliente) {
        LocalDate fechaEstimadaFallecimiento = cliente.getFechaNacimiento()
                .plusYears(ESPERANZA_VIDA);

        return ClienteResponseDTO.builder()
                .id(cliente.getId())
                .nombre(cliente.getNombre())
                .apellido(cliente.getApellido())
                .edad(cliente.getEdad())
                .fechaNacimiento(cliente.getFechaNacimiento())
                .fechaEstimadaFallecimiento(fechaEstimadaFallecimiento)
                .build();
    }
}