package com.microservicios.users.service.impl;

import com.microservicios.users.entity.User;
import com.microservicios.users.repository.UserRepository;
import com.microservicios.users.service.UserService;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

// Implementación manual del servicio de usuarios
// Capa de negocio: contiene la lógica de la aplicación
@Service
public class UserServiceImpl implements UserService {

    // Inyección por constructor (obligatorio en el proyecto)
    private final UserRepository userRepository;

    public UserServiceImpl(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public List<User> findAll() {
        // Delega en JpaRepository: SELECT * FROM users
        return userRepository.findAll();
    }

    @Override
    public User findById(Long id) {
        // Busca por ID, lanza RuntimeException si no existe (se puede personalizar)
        return userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found with id: " + id));
    }

    @Override
    public User save(User user) {
        // Asigna la fecha actual antes de guardar
        user.setCreatedAt(LocalDateTime.now());
        return userRepository.save(user);
    }
}
