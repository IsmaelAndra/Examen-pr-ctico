package com.microservicios.library.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.Column;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

// Entidad JPA que representa la tabla "books" en la base de datos PostgreSQL
// Mapea objeto-relacional: cada campo es una columna en la BD
@Entity // Marca la clase como una entidad JPA (se mapea a una tabla)
@Table(name = "books") // Nombre de la tabla en la base de datos
@Data // Lombok: genera getters, setters, toString, equals, hashCode
@NoArgsConstructor // Lombok: constructor vacío (requerido por JPA)
@AllArgsConstructor // Lombok: constructor con todos los campos
public class Book {

    @Id // Clave primaria
    @GeneratedValue(strategy = GenerationType.IDENTITY) // Autoincremental (lo genera PostgreSQL)
    private Long id;

    @Column(nullable = false) // NOT NULL en BD
    private String title;

    @Column(nullable = false)
    private String author;

    @Column(unique = true) // Valor único (no pueden existir dos libros con el mismo ISBN)
    private String isbn;

    @Column(name = "published_date") // Nombre personalizado para la columna en BD
    private LocalDate publishedDate;

    @Column(nullable = false)
    private String genre;

    @Column(nullable = false)
    private Boolean available = true; // Valor por defecto: true (disponible)
}
