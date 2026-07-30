package com.ingeyma.authapi.controlador;

import com.ingeyma.authapi.dto.AuthResponse;
import com.ingeyma.authapi.dto.LoginRequest;
import com.ingeyma.authapi.dto.RegistroRequest;
import com.ingeyma.authapi.modelo.Usuario;
import com.ingeyma.authapi.servicio.AutenticacionServicio;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * Controlador REST del servicio web de Registro e Inicio de Sesión.
 *
 * {@code @RestController} = {@code @Controller} + {@code @ResponseBody}:
 * cada método retorna directamente un objeto Java (aquí, dentro de un
 * {@link ResponseEntity}), y Spring lo serializa automáticamente a
 * JSON en el cuerpo de la respuesta HTTP — no se renderiza ninguna
 * vista HTML, a diferencia del controlador Spring MVC de la evidencia
 * anterior (módulo de Programación con Thymeleaf).
 *
 * Todas las rutas de este controlador quedan bajo el prefijo
 * {@code /api/auth}, definido una sola vez con {@code @RequestMapping}
 * a nivel de clase.
 */
@RestController
@RequestMapping("/api/auth")
@Tag(name = "Autenticación", description = "Registro e inicio de sesión de usuarios")
public class AutenticacionController {

    private final AutenticacionServicio autenticacionServicio;

    public AutenticacionController(AutenticacionServicio autenticacionServicio) {
        this.autenticacionServicio = autenticacionServicio;
    }

    /**
     * POST /api/auth/registro
     *
     * Registra un nuevo usuario. Responde:
     * <ul>
     *   <li>201 Created, si el registro fue exitoso.</li>
     *   <li>409 Conflict, si el nombre de usuario ya existe (ver
     *       {@link com.ingeyma.authapi.excepciones.ManejadorExcepcionesGlobal}).</li>
     *   <li>400 Bad Request, si los datos enviados no pasan las
     *       validaciones de {@link RegistroRequest} (@Valid).</li>
     * </ul>
     *
     * @param peticion cuerpo JSON con nombreUsuario y contrasena
     * @return AuthResponse con el resultado de la operación
     */
    @Operation(summary = "Registrar un nuevo usuario")
    @PostMapping("/registro")
    public ResponseEntity<AuthResponse> registrar(@Valid @RequestBody RegistroRequest peticion) {
        Usuario usuarioCreado = autenticacionServicio.registrar(peticion);

        AuthResponse respuesta = AuthResponse.exitosa(
                "Usuario registrado exitosamente.",
                usuarioCreado.getNombreUsuario());

        // HttpStatus.CREATED (201): código HTTP estándar para indicar
        // que la petición creó un nuevo recurso en el servidor.
        return ResponseEntity.status(HttpStatus.CREATED).body(respuesta);
    }

    /**
     * POST /api/auth/login
     *
     * Autentica a un usuario. Responde:
     * <ul>
     *   <li>200 OK, con "Autenticación satisfactoria" si las credenciales son correctas.</li>
     *   <li>401 Unauthorized, con el mensaje de error, si son incorrectas
     *       (ver {@link com.ingeyma.authapi.excepciones.ManejadorExcepcionesGlobal}).</li>
     * </ul>
     *
     * @param peticion cuerpo JSON con nombreUsuario y contrasena
     * @return AuthResponse con el resultado de la autenticación
     */
    @Operation(summary = "Iniciar sesión con usuario y contraseña")
    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(@Valid @RequestBody LoginRequest peticion) {
        Usuario usuarioAutenticado = autenticacionServicio.autenticar(peticion);

        AuthResponse respuesta = AuthResponse.exitosa(
                "Autenticación satisfactoria.",
                usuarioAutenticado.getNombreUsuario());

        return ResponseEntity.ok(respuesta);
    }
}
