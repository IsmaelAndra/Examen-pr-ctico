package com.microservicios.library.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

// DTO para enviar datos al cliente en las respuestas JSON
// Nunca se devuelve la entidad Book directamente (buena práctica REST)
@Builder // Lombok: patrón Builder para construir instancias fácilmente
@Data
@NoArgsConstructor
@AllArgsConstructor
public class BookResponseDTO {

    private Long id;
    private String title;
    private String author;
    private String isbn;
    private LocalDate publishedDate;
    private String genre;
    private Boolean available;
}
