package com.eternapiel.ventas;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Clase principal de la aplicacion. Al ejecutarla, Spring Boot levanta
 * un servidor web embebido (Tomcat) y expone el modulo de ventas de
 * EternaPiel en http://localhost:8080/ventas
 */
@SpringBootApplication
public class VentasApplication {

    public static void main(String[] args) {
        SpringApplication.run(VentasApplication.class, args);
    }
}
