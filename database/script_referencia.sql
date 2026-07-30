-- ============================================================
-- Script de referencia - Servicio de Registro e Inicio de Sesión
-- ============================================================
-- NOTA: Este script es solo de referencia/documentación. La tabla se
-- crea automáticamente al arrancar la aplicación (propiedad
-- spring.jpa.hibernate.ddl-auto=update en application.properties),
-- a partir de la entidad Usuario.java. No es necesario ejecutar este
-- script manualmente para que el servicio funcione.

CREATE DATABASE IF NOT EXISTS db_auth_api
    CHARACTER SET utf8mb4
    COLLATE utf8mb4_spanish_ci;

USE db_auth_api;

CREATE TABLE IF NOT EXISTS usuario (
    id_usuario        BIGINT AUTO_INCREMENT PRIMARY KEY,
    nombre_usuario     VARCHAR(50)  NOT NULL UNIQUE,
    contrasena_hash     VARCHAR(255) NOT NULL,
    fecha_registro       DATETIME     NOT NULL
);
