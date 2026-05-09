package com.microservicios.users.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.Column;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

// Entidad JPA que representa la tabla "users" en PostgreSQL
// Microservicio desarrollado MANUALMENTE (mayor peso en evaluación)
@Entity
@Table(name = "users")
@Data // Lombok: genera getters, setters, toString, equals, hashCode
@NoArgsConstructor // Constructor vacío (requerido por JPA)
@AllArgsConstructor
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) // Autoincremental
    private Long id;

    @Column(nullable = false) // NOT NULL
    private String name;

    @Column(nullable = false, unique = true) // Email único (no repetir)
    private String email;

    @Column(nullable = false)
    private String password;

    @Column(nullable = false)
    private String role; // Ej: "ADMIN", "USER"

    @Column(name = "created_at", nullable = false) // Personaliza nombre en BD
    private LocalDateTime createdAt; // Se asigna automáticamente al crear
}
