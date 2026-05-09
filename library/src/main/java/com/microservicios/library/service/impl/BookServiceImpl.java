package com.microservicios.library.service.impl;

import com.microservicios.library.dto.BookRequestDTO;
import com.microservicios.library.dto.BookResponseDTO;
import com.microservicios.library.entity.Book;
import com.microservicios.library.exception.ResourceNotFoundException;
import com.microservicios.library.repository.BookRepository;
import com.microservicios.library.service.BookService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

// Implementación de la interfaz BookService
// Capa de negocio: contiene la lógica de la aplicación
@Service // Marca la clase como un servicio de Spring (componente de negocio)
public class BookServiceImpl implements BookService {

    // Inyección por constructor (obligatorio en el proyecto, NO usar @Autowired en campos)
    private final BookRepository bookRepository;

    // Constructor injection: Spring inyecta automáticamente BookRepository
    public BookServiceImpl(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    @Override
    public Page<BookResponseDTO> findAll(Pageable pageable) {
        // findAll(Pageable) devuelve una página de resultados
        // map convierte cada entidad Book a BookResponseDTO
        return bookRepository.findAll(pageable)
                .map(this::toResponseDTO);
    }

    @Override
    public BookResponseDTO findById(Long id) {
        // Busca por ID, lanza excepción personalizada si no existe
        Book book = bookRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Book not found with id: " + id));
        return toResponseDTO(book);
    }

    @Override
    public List<BookResponseDTO> findByTitle(String title) {
        // Busca libros cuyo título contenga el texto (case insensitive)
        return bookRepository.findByTitleContainingIgnoreCase(title)
                .stream()
                .map(this::toResponseDTO)
                .toList();
    }

    @Override
    public List<BookResponseDTO> findByAuthor(String author) {
        return bookRepository.findByAuthorContainingIgnoreCase(author)
                .stream()
                .map(this::toResponseDTO)
                .toList();
    }

    @Override
    public BookResponseDTO save(BookRequestDTO dto) {
        // Convierte DTO → Entidad, guarda en BD, convierte Entidad → DTO de respuesta
        Book book = new Book();
        book.setTitle(dto.getTitle());
        book.setAuthor(dto.getAuthor());
        book.setIsbn(dto.getIsbn());
        book.setPublishedDate(dto.getPublishedDate());
        book.setGenre(dto.getGenre());
        book.setAvailable(dto.getAvailable() != null ? dto.getAvailable() : true);
        return toResponseDTO(bookRepository.save(book));
    }

    @Override
    public BookResponseDTO update(Long id, BookRequestDTO dto) {
        // Primero verifica que el libro existe, luego actualiza todos los campos
        Book book = bookRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Book not found with id: " + id));
        book.setTitle(dto.getTitle());
        book.setAuthor(dto.getAuthor());
        book.setIsbn(dto.getIsbn());
        book.setPublishedDate(dto.getPublishedDate());
        book.setGenre(dto.getGenre());
        book.setAvailable(dto.getAvailable() != null ? dto.getAvailable() : book.getAvailable());
        return toResponseDTO(bookRepository.save(book));
    }

    @Override
    public BookResponseDTO patchAvailability(Long id, Boolean available) {
        // PATCH: solo modifica el campo "available" (actualización parcial)
        Book book = bookRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Book not found with id: " + id));
        book.setAvailable(available);
        return toResponseDTO(bookRepository.save(book));
    }

    @Override
    public void delete(Long id) {
        // Verifica existencia antes de eliminar (evita excepción de JPA)
        Book book = bookRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Book not found with id: " + id));
        bookRepository.delete(book);
    }

    // Método privado para convertir entidad → DTO (evita exponer la entidad)
    private BookResponseDTO toResponseDTO(Book book) {
        return BookResponseDTO.builder()
                .id(book.getId())
                .title(book.getTitle())
                .author(book.getAuthor())
                .isbn(book.getIsbn())
                .publishedDate(book.getPublishedDate())
                .genre(book.getGenre())
                .available(book.getAvailable())
                .build();
    }
}
