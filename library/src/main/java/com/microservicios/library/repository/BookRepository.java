package com.microservicios.library.repository;

import com.microservicios.library.entity.Book;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

// Capa de persistencia: accede a la base de datos
// Spring Data JPA implementa automáticamente los métodos CRUD básicos
@Repository // Indica que es un componente de repositorio (Spring lo gestiona)
public interface BookRepository extends JpaRepository<Book, Long> {

    // Spring Data JPA genera automáticamente la consulta SQL a partir del nombre del método
    // SELECT * FROM books WHERE LOWER(title) LIKE LOWER(CONCAT('%', :title, '%'))
    List<Book> findByTitleContainingIgnoreCase(String title);

    // SELECT * FROM books WHERE LOWER(author) LIKE LOWER(CONCAT('%', :author, '%'))
    List<Book> findByAuthorContainingIgnoreCase(String author);
}
