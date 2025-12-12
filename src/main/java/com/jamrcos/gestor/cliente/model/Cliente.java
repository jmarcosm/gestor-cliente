package com.jamrcos.gestor.cliente.model;

import jakarta.persistence.*;
import jakarta.validation.constraints. NotBlank;
import jakarta. validation.constraints.NotNull;
import jakarta.validation.constraints.Past;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.Period;

/**
 * Entidad que representa un Cliente en el sistema.
 * 
 * Almacena información personal del cliente incluyendo nombre, apellido,
 * edad y fecha de nacimiento.  La edad se calcula automáticamente. 
 */
@Entity
@Table(name = "clientes")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Cliente {

    @Id
    @GeneratedValue(strategy = GenerationType. IDENTITY)
    private Long id;

    @NotBlank(message = "El nombre es obligatorio")
    @Column(nullable = false, length = 100)
    private String nombre;

    @NotBlank(message = "El apellido es obligatorio")
    @Column(nullable = false, length = 100)
    private String apellido;

    @NotNull(message = "La fecha de nacimiento es obligatoria")
    @Past(message = "La fecha de nacimiento debe ser en el pasado")
    @Column(name = "fecha_nacimiento", nullable = false)
    private LocalDate fechaNacimiento;

    @Column(nullable = false)
    private Integer edad;

    /**
     * Calcula la edad del cliente basándose en su fecha de nacimiento.
     * Este método es llamado automáticamente antes de persistir o actualizar. 
     */
    @PrePersist
    @PreUpdate
    public void calcularEdad() {
        if (this.fechaNacimiento != null) {
            this.edad = Period.between(this.fechaNacimiento, LocalDate.now()).getYears();
        }
    }
}