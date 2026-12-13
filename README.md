# UTEQ — API REST de gestión de profesores

Bases de la Programación Web · Unidad 2 · Tarea 2 (individual).
**Autor:** Almeida Coello Byron Omar · **Recurso asignado:** Profesor · **Endpoint principal:** `/api/profesores`

API REST con Spring Boot 4.1.3, Java 21, Maven, Spring Web MVC, Spring Data JPA, Bean Validation y base de datos H2 en memoria.

## Descripción del recurso

| Atributo | Tipo | Restricción |
|---|---|---|
| id | Long | Autogenerado |
| codigo | String | Generado (`PROF-0001`) a partir del id; no se guarda en la BD |
| cedula | String | Obligatoria, única, 10 dígitos |
| nombres, apellidos | String | Obligatorios |
| correo | String | Obligatorio, formato de correo |
| especialidad | String | Obligatoria |
| horasSemanales | Integer | Obligatoria, de 1 a 40 |
| fechaContratacion | LocalDate | Obligatoria, no puede ser futura |
| estado | boolean | Activo (`true`) / inactivo (`false`) |

### Reglas de negocio

1. La cédula es única: no se permiten dos profesores con la misma cédula (HTTP 409).
2. Las horas semanales deben estar entre 1 y 40 y la fecha de contratación no puede ser futura (HTTP 400).
3. Todo profesor nuevo se registra como activo y su código `PROF-xxxx` se genera automáticamente.

## Arquitectura

Cliente HTTP → `ProfesorController` → `ProfesorService` → `ProfesorRepository` → H2.

Paquetes: `model`, `repository`, `service`, `controller`, `component`, `dto`, `error`. La inyección de dependencias se hace por constructor.

## Requisitos

- JDK 21
- Conexión a Maven Central (primera ejecución)
- Postman (para la colección de pruebas)

## Ejecución

Windows:

```powershell
.\mvnw.cmd clean verify
.\mvnw.cmd spring-boot:run
```

Linux/macOS:

```bash
./mvnw clean verify
./mvnw spring-boot:run
```

La API queda disponible en `http://localhost:8080`. Al iniciar se cargan 10 profesores ficticios.

## H2 Console

- URL: http://localhost:8080/h2-console
- Driver: `org.h2.Driver`
- JDBC URL: `jdbc:h2:mem:profesoresdb;DB_CLOSE_DELAY=-1`
- Usuario: `sa` · Contraseña: vacía

```sql
SELECT * FROM PROFESORES;
```

Los datos se pierden al detener la aplicación. Solo para desarrollo.

## Endpoints

| Método | Ruta | Descripción | Códigos |
|---|---|---|---|
| GET | `/api/profesores` | Listar registros | 200 |
| GET | `/api/profesores/{id}` | Consultar por ID | 200 / 404 |
| POST | `/api/profesores` | Crear | 201 / 400 / 409 |
| PUT | `/api/profesores/{id}` | Actualización completa | 200 / 400 / 404 / 409 |
| PATCH | `/api/profesores/{id}` | Actualización parcial | 200 / 400 / 404 / 409 |
| DELETE | `/api/profesores/{id}` | Eliminar | 204 / 404 |
| GET | `/api/profesores/activos` | Profesores activos | 200 |
| GET | `/api/profesores/total` | Contar registros | 200 |
| GET | `/api/profesores/buscar?valor=...` | Buscar por apellido (contiene) | 200 / 400 |
| GET | `/api/profesores/filtrar?criterio=...` | Filtrar por especialidad | 200 / 400 |

Ejemplo POST:

```json
{
  "cedula": "0901000011",
  "nombres": "Roberto Carlos",
  "apellidos": "Alcívar Mejía",
  "correo": "ralcivar@example.com",
  "especialidad": "Programación",
  "horasSemanales": 20,
  "fechaContratacion": "2024-02-05"
}
```

Ejemplo PATCH (solo cambia lo enviado):

```json
{ "horasSemanales": 15, "estado": false }
```

## Pruebas con Postman

Importar `postman/GestionProfesores.postman_collection.json`, iniciar la aplicación y ejecutar la colección en orden con Collection Runner (21 solicitudes: casos exitosos y errores 200, 201, 204, 400, 404 y 409). Reiniciar la aplicación antes de repetirla.

## Alcance

Práctica con datos ficticios, sin frontend ni relaciones entre entidades.
