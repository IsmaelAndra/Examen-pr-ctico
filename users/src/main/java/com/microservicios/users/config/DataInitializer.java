package com.microservicios.users.config;

import com.microservicios.users.entity.User;
import com.microservicios.users.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.List;

@Component
public class DataInitializer implements CommandLineRunner {

    private final UserRepository userRepository;

    public DataInitializer(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public void run(String... args) {
        if (userRepository.count() > 0) return;

        List<User> users = List.of(
                new User(null, "Juan Pérez", "juan@email.com", "123456", "ADMIN", LocalDateTime.now()),
                new User(null, "María García", "maria@email.com", "123456", "USER", LocalDateTime.now()),
                new User(null, "Carlos López", "carlos@email.com", "123456", "USER", LocalDateTime.now()),
                new User(null, "Ana Martínez", "ana@email.com", "123456", "ADMIN", LocalDateTime.now()),
                new User(null, "Pedro Rodríguez", "pedro@email.com", "123456", "USER", LocalDateTime.now()),
                new User(null, "Laura Sánchez", "laura@email.com", "123456", "USER", LocalDateTime.now()),
                new User(null, "Miguel Ángel", "miguel@email.com", "123456", "USER", LocalDateTime.now()),
                new User(null, "Sofía Torres", "sofia@email.com", "123456", "USER", LocalDateTime.now()),
                new User(null, "Diego Ramírez", "diego@email.com", "123456", "USER", LocalDateTime.now()),
                new User(null, "Valentina Ortiz", "valentina@email.com", "123456", "USER", LocalDateTime.now()),
                new User(null, "Andrés Morales", "andres@email.com", "123456", "USER", LocalDateTime.now()),
                new User(null, "Camila Herrera", "camila@email.com", "123456", "ADMIN", LocalDateTime.now()),
                new User(null, "Fernando Castro", "fernando@email.com", "123456", "USER", LocalDateTime.now()),
                new User(null, "Isabella Ríos", "isabella@email.com", "123456", "USER", LocalDateTime.now()),
                new User(null, "Gabriel Mendoza", "gabriel@email.com", "123456", "USER", LocalDateTime.now()),
                new User(null, "Luciana Vega", "luciana@email.com", "123456", "USER", LocalDateTime.now()),
                new User(null, "Santiago Paredes", "santiago@email.com", "123456", "USER", LocalDateTime.now()),
                new User(null, "Valeria Campos", "valeria@email.com", "123456", "USER", LocalDateTime.now()),
                new User(null, "Mateo Delgado", "mateo@email.com", "123456", "USER", LocalDateTime.now()),
                new User(null, "Emilia Flores", "emilia@email.com", "123456", "USER", LocalDateTime.now())
        );
        userRepository.saveAll(users);
        System.out.println("--- 20 usuarios insertados en users_db ---");
    }
}
