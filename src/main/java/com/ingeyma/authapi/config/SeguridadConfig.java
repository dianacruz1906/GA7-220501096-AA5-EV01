package com.ingeyma.authapi.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

/**
 * Configuración del componente encargado de "hashear" (cifrar de forma
 * irreversible) las contraseñas de los usuarios.
 *
 * Se utiliza {@link BCryptPasswordEncoder}, el algoritmo estándar de
 * la industria para almacenamiento de contraseñas: a diferencia de un
 * hash simple (como SHA-256), BCrypt incorpora automáticamente un
 * "salt" (valor aleatorio) distinto en cada contraseña, lo que impide
 * que dos usuarios con la misma contraseña tengan el mismo hash
 * almacenado, y dificulta los ataques por tablas precalculadas
 * (rainbow tables).
 *
 * Se declara como un {@code @Bean} (en vez de instanciarlo
 * directamente donde se necesite) para que Spring lo administre como
 * un único objeto compartido, inyectable por constructor en cualquier
 * clase que lo requiera (ver AutenticacionServicio).
 */
@Configuration
public class SeguridadConfig {

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
}
