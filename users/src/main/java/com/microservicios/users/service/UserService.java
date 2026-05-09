package com.microservicios.users.service;

import com.microservicios.users.entity.User;

import java.util.List;

// Interfaz de la capa de negocio para Users
// Define los métodos que expone el servicio (implementación manual)
public interface UserService {

    List<User> findAll(); // Obtener todos los usuarios

    User findById(Long id); // Buscar por ID, lanza excepción si no existe

    User save(User user); // Crear usuario (asigna createdAt automáticamente)
}
