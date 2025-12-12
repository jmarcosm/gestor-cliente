package com.jamrcos.gestor.cliente.repository;

import com.jamrcos.gestor.cliente.model.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Repositorio para operaciones de persistencia de Cliente.
 * 
 * Proporciona acceso a datos mediante Spring Data JPA con consultas
 * personalizadas para cálculos estadísticos.
 */
@Repository
public interface ClienteRepository extends JpaRepository<Cliente, Long> {

    /**
     * Obtiene todas las edades de los clientes para cálculos estadísticos.
     * 
     * @return Lista de edades de todos los clientes
     */
    @Query("SELECT c.edad FROM Cliente c")
    List<Integer> findAllEdades();
}