package com.microservicios.library.controller;

import com.microservicios.library.dto.BookRequestDTO;
import com.microservicios.library.dto.BookResponseDTO;
import com.microservicios.library.service.BookService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

// Capa de presentación: expone los endpoints REST
// Recibe peticiones HTTP, delega en Service, devuelve respuestas JSON
@RestController // Combina @Controller + @ResponseBody (devuelve JSON automáticamente)
@RequestMapping("/api/books") // Prefijo común para todos los endpoints de este controlador
public class BookController {

    // Inyección por constructor (no usar @Autowired en campos)
    private final BookService bookService;

    public BookController(BookService bookService) {
        this.bookService = bookService;
    }

    // GET /api/books?page=0&size=5 — Listar libros con paginación
    @GetMapping
    public ResponseEntity<Page<BookResponseDTO>> findAll(Pageable pageable) {
        // Pageable lo obtiene automáticamente de los parámetros ?page= &size=
        return ResponseEntity.ok(bookService.findAll(pageable));
    }

    // GET /api/books/{id} — Obtener libro por ID
    @GetMapping("/{id}")
    public ResponseEntity<BookResponseDTO> findById(@PathVariable("id") Long id) {
        // @PathVariable extrae el valor de {id} desde la URL
        return ResponseEntity.ok(bookService.findById(id));
    }

    // GET /api/books/search/title?title=clean — Buscar por título
    @GetMapping("/search/title")
    public ResponseEntity<List<BookResponseDTO>> findByTitle(@RequestParam("title") String title) {
        // @RequestParam extrae el query parameter ?title=
        return ResponseEntity.ok(bookService.findByTitle(title));
    }

    // GET /api/books/search/author?author=martin — Buscar por autor
    @GetMapping("/search/author")
    public ResponseEntity<List<BookResponseDTO>> findByAuthor(@RequestParam("author") String author) {
        return ResponseEntity.ok(bookService.findByAuthor(author));
    }

    // POST /api/books — Crear nuevo libro
    @PostMapping
    public ResponseEntity<BookResponseDTO> save(@Valid @RequestBody BookRequestDTO dto) {
        // @Valid activa las validaciones de Jakarta Validation (ej: @NotBlank)
        // @RequestBody convierte el JSON del body al DTO automáticamente
        // HTTP 201 Created (recurso creado)
        return ResponseEntity.status(HttpStatus.CREATED).body(bookService.save(dto));
    }

    // PUT /api/books/{id} — Actualizar libro completo
    @PutMapping("/{id}")
    public ResponseEntity<BookResponseDTO> update(@PathVariable("id") Long id, @Valid @RequestBody BookRequestDTO dto) {
        // PUT reemplaza todos los campos del recurso
        return ResponseEntity.ok(bookService.update(id, dto));
    }

    // PATCH /api/books/{id}/availability — Actualizar solo disponibilidad
    @PatchMapping("/{id}/availability")
    public ResponseEntity<BookResponseDTO> patchAvailability(@PathVariable("id") Long id, @RequestBody BookRequestDTO dto) {
        // PATCH modifica parcialmente (solo cambia el campo available)
        return ResponseEntity.ok(bookService.patchAvailability(id, dto.getAvailable()));
    }

    // DELETE /api/books/{id} — Eliminar libro
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable("id") Long id) {
        bookService.delete(id);
        // HTTP 204 No Content (operación exitosa sin cuerpo de respuesta)
        return ResponseEntity.noContent().build();
    }
}
