# AGENTS.md — Examen Práctico Microservicios

## Estado Actual del Proyecto (verificado)

3 módulos Gradle independientes (wrapper 8.14.4, Java 25, Spring Boot 3.5.14, Spring Cloud 2025.0.2). **Implementación completa.**

### eureka/
- `EurekaApplication.java` —  tiene `@EnableEurekaServer`
- `application.properties` —  puerto 8761, config Eureka completa
- Tests:  pasan (1 test contextLoads)

### library/ (generado con IA — skill)
- `entity/Book.java` —  JPA entity con validaciones
- `dto/BookRequestDTO.java` + `BookResponseDTO.java` —  DTOs con Jakarta Validation
- `repository/BookRepository.java` —  `findByTitleContainingIgnoreCase`, `findByAuthorContainingIgnoreCase`
- `service/BookService.java` + `impl/BookServiceImpl.java` —  constructor injection
- `controller/BookController.java` —  endpoints CRUD + PATCH + paginación
- `exception/ResourceNotFoundException.java` + `GlobalExceptionHandler.java` —  `@RestControllerAdvice`
- `application.properties` —  PostgreSQL + Eureka config
- Tests:  pasan con H2 en perfil "test"

### users/ (manual — mayor peso)
- `entity/User.java` —  JPA entity
- `repository/UserRepository.java` —  `JpaRepository`
- `service/UserService.java` + `impl/UserServiceImpl.java` —  constructor injection
- `controller/UserController.java` —  GET listar, GET por ID, POST
- `application.properties` —  PostgreSQL + Eureka config
- Tests:  pasan con H2 en perfil "test"

---

## Especificación del Examen

### Tecnologías
Java 25 · Spring Boot 3.5.14 · Spring Cloud 2025.0.2 · Gradle 8.14.4 · PostgreSQL · Lombok · Jakarta Validation

### Arquitectura por Capas (todos los microservicios)
```
controller/  service/  service/impl/  repository/  entity/  dto/  exception/  validations/  config/
```

### Convenciones
- **Constructor injection** obligatorio (no `@Autowired` en campos)
- **Nombres RESTful en plural**: `/api/books`, `/api/users`
- **JSON** request/response en todos los endpoints
- `@RestController` + `@RequestMapping` + `ResponseEntity`

### Base de Datos
Crear previamente:
```sql
CREATE DATABASE library_db;
CREATE DATABASE users_db;
```

---

## Microservicio 1 — library (generado con IA vía skill)

**Puerto:** 8081 · **Nombre:** `library-service` · **Paquete:** `com.microservicios.library`

### Entidad Book
| Campo | Tipo | Restricción |
|-------|------|-------------|
| id | Long | PK autoincrement |
| title | String | `@NotBlank` |
| author | String | `@NotBlank` |
| isbn | String | Unique |
| publishedDate | LocalDate | `@NotNull` |
| genre | String | `@NotBlank` |
| available | Boolean | default true |

### DTOs
- `BookRequestDTO` — usado en POST y PUT
- `BookResponseDTO` — usado en respuestas (nunca devolver entidades)

### Repository
```java
BookRepository extends JpaRepository<Book, Long> {
    List<Book> findByTitleContainingIgnoreCase(String title);
    List<Book> findByAuthorContainingIgnoreCase(String author);
}
```

### Service
```java
Page<BookResponseDTO> findAll(Pageable pageable);
BookResponseDTO findById(Long id);
List<BookResponseDTO> findByTitle(String title);
List<BookResponseDTO> findByAuthor(String author);
BookResponseDTO save(BookRequestDTO dto);
BookResponseDTO update(Long id, BookRequestDTO dto);
BookResponseDTO patchAvailability(Long id, Boolean available);
void delete(Long id);
```

### Endpoints
| Método | Ruta | Descripción |
|--------|------|-------------|
| GET | `/api/books?page=0&size=5` | Listar paginado |
| GET | `/api/books/{id}` | Por ID |
| GET | `/api/books/search/title?title=clean` | Por título |
| GET | `/api/books/search/author?author=martin` | Por autor |
| POST | `/api/books` | Crear |
| PUT | `/api/books/{id}` | Actualización completa |
| PATCH | `/api/books/{id}/availability` | Solo disponibilidad |
| DELETE | `/api/books/{id}` | Eliminar |

### application.properties
```properties
server.port=8081
spring.application.name=library-service
spring.datasource.url=jdbc:postgresql://localhost:5432/library_db
spring.datasource.username=postgres
spring.datasource.password=postgres
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
eureka.client.service-url.defaultZone=http://localhost:8761/eureka
```

### Requisitos obligatorios
 Compilar ·  Ejecutar ·  Registrarse en Eureka ·  CRUD completo ·  PATCH ·  Paginación  
 Búsqueda por nombre y autor ·  DTOs ·  Manejo de excepciones ·  Constructor injection ·  Capas

### No hacer
❌ Thymeleaf · ❌ HTML · ❌ Field injection · ❌ H2 · ❌ Lógica en controllers · ❌ Devolver entidades

### Evidencia del Skill
Guardar el prompt usado y documentarlo en README. El prompt sugerido está al final de este archivo.

---

## Microservicio 2 — users (manual — mayor peso)

**Puerto:** 8082 · **Nombre:** `users-service` · **Paquete:** `com.microservicios.users`  
⚠️ **NO usar IA para desarrollarlo**

### Entidad User
| Campo | Tipo |
|-------|------|
| id | Long |
| name | String |
| email | String |
| password | String |
| role | String |
| createdAt | LocalDateTime |

### Endpoints mínimos
| Método | Ruta | Descripción |
|--------|------|-------------|
| GET | `/api/users` | Listar todos |
| GET | `/api/users/{id}` | Por ID |
| POST | `/api/users` | Crear |

### application.properties
```properties
server.port=8082
spring.application.name=users-service
spring.datasource.url=jdbc:postgresql://localhost:5432/users_db
spring.datasource.username=postgres
spring.datasource.password=postgres
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
eureka.client.service-url.defaultZone=http://localhost:8761/eureka
```

---

## Microservicio 3 — Eureka Server

**Puerto:** 8761 · **Nombre:** `eureka-server` · **Paquete:** `com.microservicios.eureka`

### Configuración requerida (pendiente)
```java
@EnableEurekaServer
@SpringBootApplication
public class EurekaApplication { }
```

```properties
server.port=8761
spring.application.name=eureka-server
eureka.client.register-with-eureka=false
eureka.client.fetch-registry=false
```

Dashboard: `http://localhost:8761`

---

## Comandos (ejecutar dentro de cada módulo)

```bash
./gradlew build        # compilar + tests
./gradlew test         # solo tests JUnit 5
./gradlew bootRun      # iniciar servicio
```

## Datos de Prueba

Cada microservicio tiene un `DataInitializer` en `config/` que inserta **20 registros** al iniciar si la BD está vacía.
- `library/` → 20 libros de tecnología
- `users/` → 20 usuarios de ejemplo

Ejecutar `test-endpoints.bat` (Windows) para probar todos los endpoints automáticamente.

## ⚠️ Flag -parameters

Spring MVC necesita los nombres de los parámetros en el bytecode. Si ves error `Name for argument of type [java.lang.Long] not specified`, asegúrate de que `build.gradle` tenga:
```groovy
compileJava {
    options.compilerArgs << '-parameters'
}
```

## Orden de Arranque

1. `eureka/`   → `./gradlew bootRun` (esperar a que inicie)
2. `library/`  → `./gradlew bootRun`
3. `users/`    → `./gradlew bootRun`

## Tests

- `eureka/`, `library/`, `users/` — todos los tests pasan con `./gradlew test`
- `library/` y `users/` usan H2 en perfil `test` (no requieren PostgreSQL para tests)
- ⚠️ La ruta del proyecto contiene `á` (acento) lo que causa `ClassNotFoundException` en tests con Gradle en Windows. Solución: copiar a ruta sin acentos (`C:\examen`) o ejecutar `build -x test`.

---

## Prompt para Skill IA (library)

```text
Genera un microservicio Spring Boot llamado library-service usando:

- Java 25
- Spring Boot 3.5.14
- PostgreSQL
- Eureka Client
- Arquitectura por capas
- DTOs
- CRUD completo
- Pageable
- Validaciones Jakarta
- Manejo global de excepciones
- Constructor injection
- Lombok
- Buenas prácticas REST

Debe generar:
- entity (Book: id, title, author, isbn, publishedDate, genre, available)
- dto (BookRequestDTO, BookResponseDTO)
- repository (JpaRepository, findByTitleContainingIgnoreCase, findByAuthorContainingIgnoreCase)
- service (interface + impl)
- controller (GET paginado, GET by id, GET by title, GET by author, POST, PUT, PATCH, DELETE)
- exception (GlobalExceptionHandler, ResourceNotFoundException)
- application.properties
- build.gradle

Paquete base: com.microservicios.library
```
