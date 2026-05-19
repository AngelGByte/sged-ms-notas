# ms-notas — SGED Colegio Bernardo O'Higgins

Microservicio de **Notas y Anotaciones** del Sistema Integral de Gestión Estudiantil Digital.

## Tecnologías
- Java 17 · Spring Boot 3.2.5 · Maven · WAR
- Spring Data JPA · MySQL 8
- SpringDoc OpenAPI (Swagger UI)
- Lombok

## Puerto
`8082`

## Base de datos
`sged_notas` — se crea automáticamente

## Prerequisitos
- JDK 17+ · Maven 3.8+ · MySQL 8 (root / system)

## Instalación y ejecución

```bash
git clone https://github.com/tu-org/ms-notas.git
cd ms-notas
mvn clean install
mvn spring-boot:run
```

## Swagger UI
```
http://localhost:8082/swagger-ui.html
```

## Endpoints — Notas

| Método | URL | Descripción |
|--------|-----|-------------|
| POST | `/api/notas` | Registrar nota |
| GET | `/api/notas/estudiante/{id}` | Notas del estudiante |
| GET | `/api/notas/curso/{id}` | Notas por curso |
| GET | `/api/notas/promedio/{estudianteId}/{asignatura}` | Promedio por asignatura |
| GET | `/api/notas/promedio-anual/{estudianteId}/{anio}` | Promedio anual |
| PUT | `/api/notas/{id}` | Actualizar nota |
| DELETE | `/api/notas/{id}` | Eliminar nota |

## Endpoints — Anotaciones

| Método | URL | Descripción |
|--------|-----|-------------|
| POST | `/api/anotaciones` | Registrar anotación |
| GET | `/api/anotaciones/estudiante/{id}` | Anotaciones del estudiante |
| GET | `/api/anotaciones/estudiante/{id}/tipo/{tipo}` | Filtrar por tipo |
| DELETE | `/api/anotaciones/{id}` | Eliminar anotación |

## Tipos de Anotación
`POSITIVA` · `NEGATIVA` · `INFORMATIVA`

## Pruebas unitarias
```bash
mvn test
```

## Patrones de diseño aplicados
- **Repository Pattern**: `NotaRepository` y `AnotacionRepository`
- **Service Layer**: lógica de cálculo de promedios y estados
- **DTO**: `NotaDTO` y `AnotacionDTO` con validaciones
