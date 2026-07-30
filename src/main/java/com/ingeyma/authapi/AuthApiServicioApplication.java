package com.ingeyma.authapi;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Clase de arranque del servicio web de Registro e Inicio de Sesión.
 *
 * Al ejecutar {@code SpringApplication.run(...)}, Spring Boot levanta
 * un servidor Tomcat embebido y expone los endpoints REST definidos en
 * {@link com.ingeyma.authapi.controlador.AutenticacionController}, sin
 * necesidad de instalar ni configurar un servidor de aplicaciones por
 * separado.
 */
@SpringBootApplication
public class AuthApiServicioApplication {

    public static void main(String[] argumentos) {
        SpringApplication.run(AuthApiServicioApplication.class, argumentos);
    }
}
