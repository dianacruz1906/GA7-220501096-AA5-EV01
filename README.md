# Servicio Web de Registro e Inicio de Sesión (API REST)

Evidencia del componente formativo **"Construcción de API"**: diseño y
codificación de un servicio web (API REST) que recibe un usuario y una
contraseña, registra nuevos usuarios, y autentica el inicio de sesión
devolviendo un mensaje de éxito o de error según corresponda.

## 1. Diseño del servicio

### 1.1 Endpoints

| Método | Ruta | Descripción | Códigos de respuesta |
|---|---|---|---|
| POST | `/api/auth/registro` | Registra un nuevo usuario | `201` creado · `409` usuario ya existe · `400` datos inválidos |
| POST | `/api/auth/login` | Autentica usuario y contraseña | `200` autenticación satisfactoria · `401` error en la autenticación |

### 1.2 Formato de las peticiones y respuestas (JSON)

**Petición — Registro** (`POST /api/auth/registro`):
```json
{
  "nombreUsuario": "diana.cruz",
  "contrasena": "MiClaveSegura123"
}
```

**Petición — Login** (`POST /api/auth/login`):
```json
{
  "nombreUsuario": "diana.cruz",
  "contrasena": "MiClaveSegura123"
}
```

**Respuesta exitosa** (login correcto, HTTP 200):
```json
{
  "exito": true,
  "mensaje": "Autenticación satisfactoria.",
  "nombreUsuario": "diana.cruz"
}
```

**Respuesta de error** (credenciales incorrectas, HTTP 401):
```json
{
  "exito": false,
  "mensaje": "Error en la autenticación: usuario o contraseña incorrectos.",
  "nombreUsuario": null
}
```

### 1.3 Decisiones de diseño

- **Contraseñas cifradas con BCrypt**, no en texto plano ni con un
  hash simple (SHA-256): BCrypt agrega automáticamente un valor
  aleatorio distinto ("salt") a cada contraseña antes de cifrarla,
  dificultando ataques de fuerza bruta y de tablas precalculadas.
- **Mismo mensaje de error** tanto si el usuario no existe como si la
  contraseña es incorrecta, para no revelar mediante la propia API qué
  nombres de usuario están registrados en el sistema (evita la
  "enumeración de usuarios").
- **Códigos de estado HTTP semánticamente correctos**: `201` para un
  recurso creado, `401` para un fallo de autenticación, `409` para un
  conflicto (usuario duplicado), `400` para datos mal formados — en
  vez de responder siempre `200` con un campo "éxito: false/true"
  únicamente, lo cual dificultaría que otros sistemas consuman esta
  API de forma estándar.
- **Documentación interactiva con Swagger/OpenAPI**: al ejecutar el
  servicio, se puede probar cada endpoint desde el navegador sin
  necesidad de Postman ni `curl` (ver sección 4).

## 2. Arquitectura y capas

```
Cliente (Postman / curl / Swagger UI)
        │  JSON
        ▼
AutenticacionController   (capa web — recibe HTTP, retorna JSON)
        │
        ▼
AutenticacionServicio     (capa de negocio — valida credenciales, aplica BCrypt)
        │
        ▼
UsuarioRepositorio         (capa de datos — Spring Data JPA)
        │
        ▼
MySQL (tabla "usuario")
```

Los errores de negocio (`UsuarioYaExisteException`,
`CredencialesInvalidasException`) se lanzan desde la capa de servicio
y se traducen a respuestas HTTP en un único lugar centralizado
(`ManejadorExcepcionesGlobal`, anotado con `@RestControllerAdvice`),
en vez de manejar cada error dentro del controlador.

## 3. Estructura del proyecto

```
auth-api-servicio/
├── pom.xml
├── README.md
├── .gitignore
├── database/
│   └── script_referencia.sql
└── src/main/
    ├── resources/
    │   └── application.properties
    └── java/com/ingeyma/authapi/
        ├── AuthApiServicioApplication.java   # Clase de arranque
        ├── config/
        │   └── SeguridadConfig.java           # Bean PasswordEncoder (BCrypt)
        ├── modelo/
        │   └── Usuario.java                    # Entidad JPA
        ├── repositorio/
        │   └── UsuarioRepositorio.java          # Spring Data JPA
        ├── dto/
        │   ├── RegistroRequest.java              # Cuerpo JSON de entrada (registro)
        │   ├── LoginRequest.java                 # Cuerpo JSON de entrada (login)
        │   └── AuthResponse.java                 # Cuerpo JSON de salida
        ├── servicio/
        │   └── AutenticacionServicio.java         # Lógica de negocio
        ├── controlador/
        │   └── AutenticacionController.java        # Endpoints REST
        └── excepciones/
            ├── UsuarioYaExisteException.java
            ├── CredencialesInvalidasException.java
            └── ManejadorExcepcionesGlobal.java       # @RestControllerAdvice
```

## 4. Cómo ejecutar el servicio

### 4.1 Requisitos
- JDK 17 o superior
- Maven
- MySQL 8 en ejecución (la base de datos y la tabla se crean
  automáticamente al arrancar; no es necesario ejecutar el script SQL
  manualmente)

### 4.2 Configuración

Ajusta `src/main/resources/application.properties` si tu usuario/contraseña
de MySQL son distintos de `root`/`root`.

### 4.3 Ejecutar

```bash
mvn clean package
java -jar target/auth-api-servicio.jar
```

El servicio queda disponible en `http://localhost:8082`.

### 4.4 Documentación interactiva (Swagger UI)

Con el servicio en ejecución, abre en el navegador:

```
http://localhost:8082/swagger-ui.html
```

Desde ahí puedes probar ambos endpoints directamente, sin instalar
Postman.

### 4.5 Probar con curl (alternativa)

**Registrar un usuario:**
```bash
curl -X POST http://localhost:8082/api/auth/registro ^
  -H "Content-Type: application/json" ^
  -d "{\"nombreUsuario\":\"diana.cruz\",\"contrasena\":\"MiClaveSegura123\"}"
```

**Iniciar sesión (correcto):**
```bash
curl -X POST http://localhost:8082/api/auth/login ^
  -H "Content-Type: application/json" ^
  -d "{\"nombreUsuario\":\"diana.cruz\",\"contrasena\":\"MiClaveSegura123\"}"
```

**Iniciar sesión (contraseña incorrecta, para ver el error):**
```bash
curl -X POST http://localhost:8082/api/auth/login ^
  -H "Content-Type: application/json" ^
  -d "{\"nombreUsuario\":\"diana.cruz\",\"contrasena\":\"clave-equivocada\"}"
```

(En PowerShell, el símbolo de continuación de línea es el acento
grave `` ` `` en vez de `^`; también puedes escribir el comando en una
sola línea.)

## 5. Estándares de codificación aplicados

- Paquetes en minúsculas por capa (`modelo`, `repositorio`, `dto`, `servicio`, `controlador`, `excepciones`, `config`)
- Clases en PascalCase, métodos/variables en camelCase
- Inyección de dependencias por constructor (no por campo)
- Comentarios Javadoc explicando el porqué de cada decisión de diseño, no solo el qué
- DTO independientes de las entidades JPA (nunca se expone la entidad `Usuario` directamente en la API)
- Manejo de errores centralizado (`@RestControllerAdvice`), en vez de bloques try/catch repetidos

## 6. Control de versiones

Proyecto creado e inicializado con **Git** desde el primer commit, con
historial incremental por capa: estructura inicial → configuración →
seguridad (BCrypt) → entidad → repositorio → DTO → excepciones →
servicio → controlador → manejador global → documentación.
