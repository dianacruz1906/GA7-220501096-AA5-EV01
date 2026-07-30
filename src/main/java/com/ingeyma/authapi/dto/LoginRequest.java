package com.ingeyma.authapi.dto;

import jakarta.validation.constraints.NotBlank;

/**
 * DTO que representa el cuerpo JSON esperado en la petición de inicio
 * de sesión: {@code POST /api/auth/login}.
 *
 * A diferencia de {@link RegistroRequest}, aquí no se valida un largo
 * mínimo de contraseña: el propósito de esta petición es verificar una
 * contraseña ya existente, no imponer una nueva política sobre ella.
 */
public class LoginRequest {

    @NotBlank(message = "El nombre de usuario es obligatorio.")
    private String nombreUsuario;

    @NotBlank(message = "La contraseña es obligatoria.")
    private String contrasena;

    public LoginRequest() {
    }

    public String getNombreUsuario() {
        return nombreUsuario;
    }

    public void setNombreUsuario(String nombreUsuario) {
        this.nombreUsuario = nombreUsuario;
    }

    public String getContrasena() {
        return contrasena;
    }

    public void setContrasena(String contrasena) {
        this.contrasena = contrasena;
    }
}
