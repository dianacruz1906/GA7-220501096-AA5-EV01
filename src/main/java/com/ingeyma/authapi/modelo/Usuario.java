package com.ingeyma.authapi.modelo;

import jakarta.persistence.*;
import java.time.LocalDateTime;

/**
 * Entidad JPA que representa a un usuario registrado en el sistema.
 *
 * La contraseña NUNCA se almacena en texto plano: el campo
 * {@code contrasenaHash} guarda únicamente el resultado de aplicarle
 * BCrypt (ver {@link com.ingeyma.authapi.config.SeguridadConfig}), de
 * forma que, aunque alguien accediera directamente a la base de
 * datos, no podría recuperar la contraseña original.
 */
@Entity
@Table(name = "usuario")
public class Usuario {

    /** Llave primaria autogenerada. */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_usuario")
    private Long idUsuario;

    /** Nombre de usuario para autenticarse; debe ser único en el sistema. */
    @Column(name = "nombre_usuario", nullable = false, unique = true, length = 50)
    private String nombreUsuario;

    /** Hash BCrypt de la contraseña (nunca la contraseña en texto plano). */
    @Column(name = "contrasena_hash", nullable = false)
    private String contrasenaHash;

    /** Fecha y hora en que el usuario fue registrado. */
    @Column(name = "fecha_registro", nullable = false)
    private LocalDateTime fechaRegistro;

    /** Constructor vacío requerido por la especificación JPA. */
    public Usuario() {
    }

    public Usuario(String nombreUsuario, String contrasenaHash) {
        this.nombreUsuario = nombreUsuario;
        this.contrasenaHash = contrasenaHash;
        this.fechaRegistro = LocalDateTime.now();
    }

    public Long getIdUsuario() {
        return idUsuario;
    }

    public void setIdUsuario(Long idUsuario) {
        this.idUsuario = idUsuario;
    }

    public String getNombreUsuario() {
        return nombreUsuario;
    }

    public void setNombreUsuario(String nombreUsuario) {
        this.nombreUsuario = nombreUsuario;
    }

    public String getContrasenaHash() {
        return contrasenaHash;
    }

    public void setContrasenaHash(String contrasenaHash) {
        this.contrasenaHash = contrasenaHash;
    }

    public LocalDateTime getFechaRegistro() {
        return fechaRegistro;
    }

    public void setFechaRegistro(LocalDateTime fechaRegistro) {
        this.fechaRegistro = fechaRegistro;
    }
}
