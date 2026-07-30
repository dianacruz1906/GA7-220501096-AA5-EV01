package com.ingeyma.authapi.dto;

/**
 * DTO de respuesta, común tanto para el registro como para el inicio
 * de sesión.
 *
 * Se retorna siempre esta misma forma de objeto (con un booleano
 * {@code exito} y un {@code mensaje} legible) para que cualquier
 * cliente que consuma la API (una app móvil, un frontend en React,
 * otro servicio) tenga un contrato de respuesta predecible y
 * consistente en ambos endpoints, en vez de un formato distinto por
 * cada operación.
 *
 * El campo {@code nombreUsuario} se incluye solo cuando la operación
 * fue exitosa, como confirmación de qué usuario quedó autenticado o
 * registrado; nunca se incluye la contraseña ni su hash en la
 * respuesta, para no exponer información sensible.
 */
public class AuthResponse {

    private boolean exito;
    private String mensaje;
    private String nombreUsuario;

    public AuthResponse() {
    }

    public AuthResponse(boolean exito, String mensaje, String nombreUsuario) {
        this.exito = exito;
        this.mensaje = mensaje;
        this.nombreUsuario = nombreUsuario;
    }

    /** Fábrica de conveniencia para una respuesta exitosa. */
    public static AuthResponse exitosa(String mensaje, String nombreUsuario) {
        return new AuthResponse(true, mensaje, nombreUsuario);
    }

    /** Fábrica de conveniencia para una respuesta de error. */
    public static AuthResponse fallida(String mensaje) {
        return new AuthResponse(false, mensaje, null);
    }

    public boolean isExito() {
        return exito;
    }

    public void setExito(boolean exito) {
        this.exito = exito;
    }

    public String getMensaje() {
        return mensaje;
    }

    public void setMensaje(String mensaje) {
        this.mensaje = mensaje;
    }

    public String getNombreUsuario() {
        return nombreUsuario;
    }

    public void setNombreUsuario(String nombreUsuario) {
        this.nombreUsuario = nombreUsuario;
    }
}
