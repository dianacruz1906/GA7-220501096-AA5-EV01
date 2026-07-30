package com.ingeyma.authapi.excepciones;

/**
 * Excepción lanzada al intentar registrar un usuario con un nombre de
 * usuario que ya existe en la base de datos (restricción de unicidad).
 */
public class UsuarioYaExisteException extends RuntimeException {

    public UsuarioYaExisteException(String nombreUsuario) {
        super("Ya existe un usuario registrado con el nombre \"" + nombreUsuario + "\".");
    }
}
