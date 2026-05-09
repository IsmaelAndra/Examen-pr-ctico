package com.microservicios.eureka;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.netflix.eureka.server.EnableEurekaServer;

// Microservicio 3: Eureka Server - Service Discovery
// Permite que los microservicios se registren y se descubran entre sí

@SpringBootApplication
@EnableEurekaServer // Habilita el servidor Eureka (registro y descubrimiento de servicios)
public class EurekaApplication {

	public static void main(String[] args) {
		SpringApplication.run(EurekaApplication.class, args);
	}

}
