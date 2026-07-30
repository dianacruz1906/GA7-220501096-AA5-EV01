package com.ingeyma.authapi.excepciones;

/**
 * Excepción lanzada cuando el usuario no existe o la contraseña no
 * coincide durante el inicio de sesión.
 *
 * Nota de seguridad importante: a propósito se usa el MISMO mensaje
 * genérico tanto si el usuario no existe como si la contraseña es
 * incorrecta (ver AutenticacionServicio). Si la API respondiera
 * mensajes distintos para cada caso ("el usuario no existe" vs. "la
 * contraseña es incorrecta"), estaría revelando a un atacante cuáles
 * nombres de usuario sí están registrados en el sistema — un problema
 * de seguridad conocido como "enumeración de usuarios".
 */
public class CredencialesInvalidasException extends RuntimeException {

    public CredencialesInvalidasException() {
        super("Error en la autenticación: usuario o contraseña incorrectos.");
    }
}
