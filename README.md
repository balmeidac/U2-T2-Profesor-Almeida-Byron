<div align="center">

  # 🎓 API REST de Gestión de Profesores

  **Universidad Técnica Estatal de Quevedo (UTEQ)**

  ![Java](https://img.shields.io/badge/Java-21-orange)
  ![Spring Boot](https://img.shields.io/badge/Spring%20Boot-4.1.3-green)
  ![Maven](https://img.shields.io/badge/Maven-3.x-red)
  ![License](https://img.shields.io/badge/License-Educational-blue)

  **Bases de la Programación Web · Unidad 2 · Tarea 2**

  [Autor](#-autor) · [Tecnologías](#-tecnologías) · [Instalación](#-instalación) · [Endpoints](#-endpoints) · [Pruebas](#-pruebas)

</div>

---

## 📋 Descripción

API REST desarrollada con **Spring Boot 4.1.3** y **Java 21** para la gestión de profesores. Implementa operaciones CRUD completas, validaciones de negocio, manejo de excepciones y base de datos H2 en memoria.

**Endpoint principal:** `/api/profesores`

## 📊 Modelo de Datos

### Entidad: Profesor

| Atributo | Tipo | Restricciones |
|----------|------|--------------|
| `id` | Long | Autogenerado por la base de datos |
| `codigo` | String | Generado dinámicamente (`PROF-0001`) basado en el ID; no persiste en BD |
| `cedula` | String | Obligatorio, único, exactamente 10 dígitos |
| `nombres` | String | Obligatorio |
| `apellidos` | String | Obligatorio |
| `correo` | String | Obligatorio, debe cumplir formato de email válido |
| `especialidad` | String | Obligatorio |
| `horasSemanales` | Integer | Obligatorio, rango: 1-40 |
| `fechaContratacion` | LocalDate | Obligatorio, no puede ser fecha futura |
| `estado` | Boolean | `true` = Activo, `false` = Inactivo |

### ⚙️ Reglas de Negocio

- **Unicidad de cédula:** No permite duplicados (retorna HTTP 409 Conflict)
- **Validación de rangos:** Horas semanales entre 1-40, fecha de contratación no futura (HTTP 400 Bad Request)
- **Estado inicial:** Todo profesor nuevo se registra como activo (`true`)
- **Generación de código:** El código `PROF-xxxx` se genera automáticamente al crear el registro

## 🏗️ Arquitectura del Proyecto

```mermaid
graph TD
    A[Cliente HTTP] --> B[ProfesorController<br/>Capa de Presentación]
    B --> C[ProfesorService<br/>Capa de Lógica de Negocio]
    C --> D[ProfesorRepository<br/>Capa de Acceso a Datos]
    D --> E[Base de Datos H2<br/>En Memoria]

    style A fill:#e1f5ff
    style B fill:#fff4e1
    style C fill:#e8f5e9
    style D fill:#f3e5f5
    style E fill:#ffebee
```

### Estructura de Paquetes

- **`model`** - Entidades JPA
- **`repository`** - Interfaces Spring Data JPA
- **`service`** - Lógica de negocio
- **`controller`** - Endpoints REST
- **`component`** - Componentes de inicialización (CargadorDatos)
- **`dto`** - Objetos de transferencia de datos
- **`error`** - Manejo global de excepciones

### Patrones de Diseño

- **Inyección de dependencias** por constructor
- **Separación de responsabilidades** por capas
- **Manejo de excepciones** centralizado con `@ControllerAdvice`

## 🛠️ Tecnologías Utilizadas

| Tecnología | Versión | Uso |
|------------|---------|-----|
| Java | 21 | Lenguaje de programación |
| Spring Boot | 4.1.3 | Framework principal |
| Spring Web MVC | - | API REST |
| Spring Data JPA | - | Persistencia de datos |
| Spring Validation | - | Validación de beans |
| H2 Database | - | Base de datos en memoria |
| Maven | 3.x | Gestión de dependencias |
| Lombok | - | Reducción de código boilerplate |

## 📦 Requisitos Previos

- **JDK 21** instalado y configurado
- **Maven** (incluido como wrapper en el proyecto)
- **Postman** (opcional, para probar la colección)
- Conexión a internet (primera ejecución para descargar dependencias)

## 🚀 Instalación y Ejecución

### Clonar el repositorio

```bash
git clone https://github.com/balmeidac/U2-T2-Profesor-Almeida-Byron.git
cd U2-T2-Profesor-Almeida-Byron
```

### Compilar y ejecutar

**Windows (PowerShell):**

```powershell
.\mvnw.cmd clean verify
.\mvnw.cmd spring-boot:run
```

**Linux/macOS:**

```bash
./mvnw clean verify
./mvnw spring-boot:run
```

### Acceso a la API

La API estará disponible en: **http://localhost:8080**

Al iniciar, se cargan automáticamente **10 profesores de prueba** en la base de datos.

## 💾 Consola H2

Para consultar directamente la base de datos en memoria:

| Configuración | Valor |
|---------------|-------|
| **URL** | http://localhost:8080/h2-console |
| **Driver Class** | `org.h2.Driver` |
| **JDBC URL** | `jdbc:h2:mem:profesoresdb;DB_CLOSE_DELAY=-1` |
| **User Name** | `sa` |
| **Password** | *(dejar vacío)* |

### Consulta SQL de ejemplo

```sql
SELECT * FROM PROFESORES;
```

> ⚠️ **Nota:** Los datos se pierden al detener la aplicación. H2 es una base de datos en memoria diseñada solo para desarrollo y pruebas.

## 🔌 Endpoints de la API

### Operaciones CRUD

| Método | Endpoint | Descripción | Códigos HTTP |
|--------|----------|-------------|--------------|
| `GET` | `/api/profesores` | Listar todos los profesores | 200 |
| `GET` | `/api/profesores/{id}` | Obtener profesor por ID | 200, 404 |
| `POST` | `/api/profesores` | Crear nuevo profesor | 201, 400, 409 |
| `PUT` | `/api/profesores/{id}` | Actualización completa | 200, 400, 404, 409 |
| `PATCH` | `/api/profesores/{id}` | Actualización parcial | 200, 400, 404, 409 |
| `DELETE` | `/api/profesores/{id}` | Eliminar profesor | 204, 404 |

### Consultas Especializadas

| Método | Endpoint | Descripción | Parámetro |
|--------|----------|-------------|-----------|
| `GET` | `/api/profesores/activos` | Listar solo profesores activos | - |
| `GET` | `/api/profesores/total` | Contar total de registros | - |
| `GET` | `/api/profesores/buscar` | Buscar por apellido | `?valor=...` |
| `GET` | `/api/profesores/filtrar` | Filtrar por especialidad | `?criterio=...` |

### Ejemplos de Uso

#### Crear profesor (POST)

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

#### Actualización parcial (PATCH)

```json
{
  "horasSemanales": 15,
  "estado": false
}
```

### Códigos de Estado HTTP

- **200 OK** - Solicitud exitosa
- **201 Created** - Recurso creado exitosamente
- **204 No Content** - Recurso eliminado exitosamente
- **400 Bad Request** - Error de validación
- **404 Not Found** - Recurso no encontrado
- **409 Conflict** - Violación de unicidad (cédula duplicada)

### Diagrama de Flujo de Endpoints

```mermaid
graph LR
    A[GET /api/profesores] --> A1[Listar todos]
    B[GET /api/profesores/{id}] --> B1[Obener por ID]
    C[POST /api/profesores] --> C1[Crear]
    D[PUT /api/profesores/{id}] --> D1[Actualizar completo]
    E[PATCH /api/profesores/{id}] --> E1[Actualizar parcial]
    F[DELETE /api/profesores/{id}] --> F1[Eliminar]
    G[GET /api/profesores/activos] --> G1[Filtrar activos]
    H[GET /api/profesores/buscar] --> H1[Buscar por apellido]
    I[GET /api/profesores/filtrar] --> I1[Filtrar por especialidad]

    style A fill:#4CAF50,color:#fff
    style B fill:#2196F3,color:#fff
    style C fill:#FF9800,color:#fff
    style D fill:#9C27B0,color:#fff
    style E fill:#E91E63,color:#fff
    style F fill:#F44336,color:#fff
    style G fill:#00BCD4,color:#fff
    style H fill:#3F51B5,color:#fff
    style I fill:#607D8B,color:#fff
```

## 📸 Capturas de Pantalla

### Consola H2

![Consola H2](images/h2-console.png)

> *Consola de H2 mostrando la tabla de profesores*

### Postman - Colección de Pruebas

![Postman Collection](images/postman-collection.png)

> *Colección de Postman con todas las solicitudes de prueba*

### Ejemplo de Respuesta API

![API Response](images/api-response.png)

> *Respuesta JSON del endpoint GET /api/profesores*

## 🧪 Pruebas con Postman

El proyecto incluye una colección de Postman completa para probar todos los endpoints.

### Pasos para ejecutar:

1. Iniciar la aplicación Spring Boot
2. Abrir Postman e importar: `postman/GestionProfesores.postman_collection.json`
3. Ejecutar la colección con **Collection Runner** en orden secuencial
4. La colección contiene **21 solicitudes** que cubren:
   - Casos exitosos (200, 201, 204)
   - Errores de validación (400)
   - Recursos no encontrados (404)
   - Conflictos de unicidad (409)

> 💡 **Tip:** Reinicia la aplicación antes de volver a ejecutar la colección para restaurar los datos iniciales.

## 📝 Alcance del Proyecto

Este proyecto es una práctica educativa que incluye:

- ✅ Datos ficticios para pruebas
- ✅ API REST completa sin frontend
- ✅ Base de datos en memoria (H2)
- ✅ Sin relaciones entre entidades
- ✅ Enfoque en backend y validaciones

---

## 👤 Autor

<div align="center">

**Byron Omar Almeida Coello**

Estudiante de Sistemas de Información
Universidad Técnica Estatal de Quevedo (UTEQ)

*Bases de la Programación Web · Semestre IV*

</div>

---

<div align="center">

  **[⬆ Volver al inicio](#-api-rest-de-gestión-de-profesores)**

</div>
