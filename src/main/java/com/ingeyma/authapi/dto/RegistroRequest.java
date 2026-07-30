package com.ingeyma.authapi.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

/**
 * DTO (Data Transfer Object) que representa el cuerpo JSON esperado
 * en la petición de registro: {@code POST /api/auth/registro}.
 *
 * Se usa un DTO específico para la petición, en vez de recibir
 * directamente la entidad {@link com.ingeyma.authapi.modelo.Usuario},
 * por dos razones: (1) el cliente envía la contraseña en texto plano
 * (no un hash, ese cálculo es responsabilidad del servidor), un campo
 * que la entidad no tiene; y (2) evita exponer en la API detalles
 * internos de la entidad (como el id o la fecha de registro), que el
 * cliente no debe poder establecer manualmente.
 *
 * Las anotaciones de validación ({@code @NotBlank}, {@code @Size}) son
 * verificadas automáticamente por Spring antes de que la petición
 * llegue al controlador, gracias a la anotación {@code @Valid} usada
 * en AutenticacionController.
 */
public class RegistroRequest {

    @NotBlank(message = "El nombre de usuario es obligatorio.")
    @Size(min = 4, max = 50, message = "El nombre de usuario debe tener entre 4 y 50 caracteres.")
    private String nombreUsuario;

    @NotBlank(message = "La contraseña es obligatoria.")
    @Size(min = 6, message = "La contraseña debe tener al menos 6 caracteres.")
    private String contrasena;

    public RegistroRequest() {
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
