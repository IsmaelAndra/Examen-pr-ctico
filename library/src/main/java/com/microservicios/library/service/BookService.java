package com.microservicios.library.service;

import com.microservicios.library.dto.BookRequestDTO;
import com.microservicios.library.dto.BookResponseDTO;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

// Interfaz de la capa de negocio (Service)
// Define los contratos que debe implementar la lógica de la aplicación
// Separa la definición de la implementación (buena práctica)
public interface BookService {

    // Pageable permite paginación: ?page=0&size=5
    Page<BookResponseDTO> findAll(Pageable pageable);

    BookResponseDTO findById(Long id);

    List<BookResponseDTO> findByTitle(String title);

    List<BookResponseDTO> findByAuthor(String author);

    BookResponseDTO save(BookRequestDTO dto);

    BookResponseDTO update(Long id, BookRequestDTO dto);

    // PATCH: actualización parcial (solo disponibilidad)
    BookResponseDTO patchAvailability(Long id, Boolean available);

    void delete(Long id);
}
