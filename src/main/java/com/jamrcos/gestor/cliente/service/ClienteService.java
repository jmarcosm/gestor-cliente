package com.jamrcos.gestor.cliente.service;


import com.jamrcos.gestor.cliente.dto.ClienteRequestDTO;
import com.jamrcos.gestor.cliente.dto.ClienteResponseDTO;
import com.jamrcos.gestor.cliente.dto.MetricasDTO;

import java.util.List;

/**
 * Interfaz del servicio de gestión de clientes.
 * 
 * Define las operaciones de negocio disponibles para la gestión de clientes
 * incluyendo CRUD y cálculo de métricas.
 */
public interface ClienteService {

    /**
     * Crea un nuevo cliente en el sistema.
     * 
     * @param clienteDTO Datos del cliente a crear
     * @return Cliente creado con todos sus datos calculados
     */
    ClienteResponseDTO crearCliente(ClienteRequestDTO clienteDTO);

    /**
     * Obtiene todos los clientes registrados con sus proyecciones.
     * 
     * @return Lista de todos los clientes con datos completos
     */
    List<ClienteResponseDTO> listarClientes();

    /**
     * Calcula y retorna métricas estadísticas sobre los clientes. 
     * 
     * @return Objeto con promedio de edad, desviación estándar y total de clientes
     */
    MetricasDTO obtenerMetricas();

    /**
     * Busca un cliente por su ID. 
     * 
     * @param id ID del cliente
     * @return Cliente encontrado
     */
    ClienteResponseDTO obtenerClientePorId(Long id);
}