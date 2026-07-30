package com.ingeyma.authapi.excepciones;

import com.ingeyma.authapi.dto.AuthResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

/**
 * Manejador global de excepciones para toda la API.
 *
 * {@code @RestControllerAdvice} centraliza en un único lugar la
 * traducción de excepciones de Java a respuestas HTTP con formato
 * JSON consistente, en vez de rodear cada método del controlador con
 * bloques try/catch repetidos. Cualquier excepción lanzada desde
 * {@link com.ingeyma.authapi.servicio.AutenticacionServicio} es
 * interceptada aquí antes de llegar al cliente.
 */
@RestControllerAdvice
public class ManejadorExcepcionesGlobal {

    /**
     * Traduce {@link CredencialesInvalidasException} a una respuesta
     * HTTP 401 (Unauthorized) — código estándar para indicar que la
     * autenticación falló.
     */
    @ExceptionHandler(CredencialesInvalidasException.class)
    public ResponseEntity<AuthResponse> manejarCredencialesInvalidas(CredencialesInvalidasException excepcion) {
        AuthResponse respuesta = AuthResponse.fallida(excepcion.getMessage());
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(respuesta);
    }

    /**
     * Traduce {@link UsuarioYaExisteException} a una respuesta HTTP
     * 409 (Conflict) — código estándar para indicar que la petición
     * entra en conflicto con el estado actual del servidor (en este
     * caso, un nombre de usuario que ya existe).
     */
    @ExceptionHandler(UsuarioYaExisteException.class)
    public ResponseEntity<AuthResponse> manejarUsuarioYaExiste(UsuarioYaExisteException excepcion) {
        AuthResponse respuesta = AuthResponse.fallida(excepcion.getMessage());
        return ResponseEntity.status(HttpStatus.CONFLICT).body(respuesta);
    }

    /**
     * Traduce los errores de validación de los DTO (@NotBlank, @Size,
     * definidos en RegistroRequest/LoginRequest) a una respuesta HTTP
     * 400 (Bad Request), combinando todos los mensajes de error en un
     * único texto legible.
     */
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<AuthResponse> manejarErroresDeValidacion(MethodArgumentNotValidException excepcion) {
        String mensajesDeError = excepcion.getBindingResult().getFieldErrors().stream()
                .map(error -> error.getDefaultMessage())
                .reduce((mensaje1, mensaje2) -> mensaje1 + " " + mensaje2)
                .orElse("Los datos enviados no son válidos.");

        AuthResponse respuesta = AuthResponse.fallida(mensajesDeError);
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(respuesta);
    }
}
