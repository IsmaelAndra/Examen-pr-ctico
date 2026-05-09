package com.microservicios.users.repository;

import com.microservicios.users.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

// Capa de persistencia para la entidad User
// Spring Data JPA implementa automáticamente: findAll(), findById(), save(), delete()
@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    // Si se necesitaran más métodos de búsqueda, se declaran aquí
    // Spring genera automáticamente la consulta desde el nombre del método
}
