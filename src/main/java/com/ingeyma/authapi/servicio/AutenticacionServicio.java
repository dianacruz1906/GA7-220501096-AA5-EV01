package com.ingeyma.authapi.servicio;

import com.ingeyma.authapi.dto.LoginRequest;
import com.ingeyma.authapi.dto.RegistroRequest;
import com.ingeyma.authapi.excepciones.CredencialesInvalidasException;
import com.ingeyma.authapi.excepciones.UsuarioYaExisteException;
import com.ingeyma.authapi.modelo.Usuario;
import com.ingeyma.authapi.repositorio.UsuarioRepositorio;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Capa de servicio (lógica de negocio) del proceso de registro e
 * inicio de sesión.
 *
 * El controlador ({@link com.ingeyma.authapi.controlador.AutenticacionController})
 * nunca accede directamente al repositorio ni maneja el hash de
 * contraseñas: esas responsabilidades quedan aisladas aquí, siguiendo
 * la misma separación de capas ya aplicada en las evidencias
 * anteriores del proyecto (Controlador → Servicio → Repositorio).
 */
@Service
public class AutenticacionServicio {

    private final UsuarioRepositorio usuarioRepositorio;
    private final PasswordEncoder passwordEncoder;

    /** Inyección de dependencias por constructor. */
    public AutenticacionServicio(UsuarioRepositorio usuarioRepositorio, PasswordEncoder passwordEncoder) {
        this.usuarioRepositorio = usuarioRepositorio;
        this.passwordEncoder = passwordEncoder;
    }

    /**
     * Registra un nuevo usuario en el sistema.
     *
     * @param peticion datos de registro ya validados (@Valid en el controlador)
     * @return el usuario recién creado
     * @throws UsuarioYaExisteException si el nombre de usuario ya está en uso
     */
    @Transactional
    public Usuario registrar(RegistroRequest peticion) {
        if (usuarioRepositorio.existsByNombreUsuario(peticion.getNombreUsuario())) {
            throw new UsuarioYaExisteException(peticion.getNombreUsuario());
        }

        // encode(): calcula el hash BCrypt de la contraseña en texto
        // plano recibida; JAMÁS se guarda ni se registra en logs la
        // contraseña original.
        String hash = passwordEncoder.encode(peticion.getContrasena());

        Usuario nuevoUsuario = new Usuario(peticion.getNombreUsuario(), hash);
        return usuarioRepositorio.save(nuevoUsuario);
    }

    /**
     * Autentica a un usuario verificando su nombre de usuario y contraseña.
     *
     * @param peticion credenciales a verificar
     * @return el usuario autenticado, si las credenciales son correctas
     * @throws CredencialesInvalidasException si el usuario no existe o
     *   la contraseña no coincide (mismo mensaje en ambos casos, ver
     *   el Javadoc de CredencialesInvalidasException)
     */
    @Transactional(readOnly = true)
    public Usuario autenticar(LoginRequest peticion) {
        Usuario usuario = usuarioRepositorio.findByNombreUsuario(peticion.getNombreUsuario())
                .orElseThrow(CredencialesInvalidasException::new);

        // matches(): compara la contraseña en texto plano recibida
        // contra el hash BCrypt almacenado. BCrypt recalcula el hash
        // internamente usando el mismo "salt" ya guardado dentro del
        // propio hash, por eso no se compara el hash directamente con
        // "==" ni se recalcula manualmente.
        boolean coincide = passwordEncoder.matches(peticion.getContrasena(), usuario.getContrasenaHash());

        if (!coincide) {
            throw new CredencialesInvalidasException();
        }

        return usuario;
    }
}
