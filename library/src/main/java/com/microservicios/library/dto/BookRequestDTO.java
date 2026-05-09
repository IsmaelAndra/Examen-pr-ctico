package com.microservicios.library.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

// DTO (Data Transfer Object) para recibir datos del cliente en POST y PUT
// NO se usa la entidad directamente para evitar exponer la estructura interna
@Data // Lombok: getters, setters, toString
@NoArgsConstructor
@AllArgsConstructor
public class BookRequestDTO {

    @NotBlank(message = "El título es obligatorio") // Jakarta Validation: no puede ser null ni vacío
    private String title;

    @NotBlank
    private String author;

    private String isbn; // Opcional: no tiene validación

    @NotNull(message = "La fecha es obligatoria")
    private LocalDate publishedDate;

    @NotBlank
    private String genre;

    private Boolean available; // Opcional: si no se envía, se asigna true por defecto
}
