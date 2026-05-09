package com.microservicios.users;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

// Microservicio 2: Users (desarrollado manualmente, mayor peso en evaluación)
// Gestión básica de usuarios con registro en Eureka

@SpringBootApplication
public class UsersApplication {

	public static void main(String[] args) {
		SpringApplication.run(UsersApplication.class, args);
	}

}
