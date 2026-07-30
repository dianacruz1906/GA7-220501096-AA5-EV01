package com.ingeyma.authapi.repositorio;

import com.ingeyma.authapi.modelo.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

/**
 * Repositorio Spring Data JPA para la entidad {@link Usuario}.
 *
 * El método {@code findByNombreUsuario} es un método de consulta
 * derivado: Spring Data JPA interpreta el nombre del método y genera
 * automáticamente la consulta SQL equivalente a
 * {@code SELECT * FROM usuario WHERE nombre_usuario = ?}, sin
 * necesidad de escribir esa sentencia SQL manualmente.
 */
@Repository
public interface UsuarioRepositorio extends JpaRepository<Usuario, Long> {

    /**
     * Busca un usuario por su nombre de usuario.
     *
     * @param nombreUsuario nombre de usuario a buscar
     * @return el usuario encontrado, envuelto en Optional (puede no existir)
     */
    Optional<Usuario> findByNombreUsuario(String nombreUsuario);

    /**
     * Verifica si ya existe un usuario registrado con ese nombre de
     * usuario, usado para validar unicidad antes de registrar uno nuevo.
     *
     * @param nombreUsuario nombre de usuario a verificar
     * @return true si ya existe, false si el nombre está disponible
     */
    boolean existsByNombreUsuario(String nombreUsuario);
}
