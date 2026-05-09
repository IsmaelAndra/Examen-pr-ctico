package com.microservicios.users.controller;

import com.microservicios.users.entity.User;
import com.microservicios.users.service.UserService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

// Capa de presentación: expone los endpoints REST para usuarios
// Implementación manual (sin IA)
@RestController
@RequestMapping("/api/users") // Prefijo común: /api/users
public class UserController {

    // Inyección por constructor
    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    // GET /api/users — Listar todos los usuarios
    @GetMapping
    public ResponseEntity<List<User>> findAll() {
        // 200 OK con la lista de usuarios
        return ResponseEntity.ok(userService.findAll());
    }

    // GET /api/users/{id} — Obtener usuario por ID
    @GetMapping("/{id}")
    public ResponseEntity<User> findById(@PathVariable("id") Long id) {
        return ResponseEntity.ok(userService.findById(id));
    }

    // POST /api/users — Crear nuevo usuario
    @PostMapping
    public ResponseEntity<User> save(@RequestBody User user) {
        // 201 Created (recurso creado exitosamente)
        return ResponseEntity.status(HttpStatus.CREATED).body(userService.save(user));
    }
}
