# Inscripción de estudiantes y cursos

API con Java 21, Spring Boot, PostgreSQL y migraciones Flyway. Se requiere Docker con Compose.

## Inicio

1. Copia `.env.example` a `.env` y completa los valores vacíos (ver [Variables](#variables)). El archivo `.env` es privado y no debe subirse a Git.
2. Ejecuta `docker compose up --build -d`.
3. Swagger está disponible en http://localhost:8080/swagger-ui.html.

PostgreSQL guarda los datos en el volumen `postgres_data`. `docker compose down` detiene los servicios sin borrar ese volumen. Eliminar el volumen borra los datos.

Flyway crea el esquema automáticamente al iniciar; Hibernate valida que las entidades coincidan con él. La asignación guarda la fecha en la zona America/Guatemala y descuenta un lugar dentro de la misma transacción.

## Variables

| Variable | Uso |
| --- | --- |
| `DATABASE_URL`, `POSTGRES_DB`, `DATABASE_USER`, `DATABASE_PASSWORD` | Conexión a PostgreSQL |
| `APP_PORT` | Puerto publicado por Docker Compose |
| `JWT_SECRET` | Clave de firma HS256, de al menos 32 bytes: `openssl rand -hex 32` |
| `JWT_ISSUER`, `JWT_EXPIRATION` | Emisor exigido y vigencia del token (opcionales) |
| `ADMIN_USERNAME`, `ADMIN_PASSWORD` | Cuenta inicial con rol `ADMIN` |
| `STUDENT_USERNAME`, `STUDENT_PASSWORD` | Cuenta inicial con rol `STUDENT` |

Las cuentas se crean al arrancar, solo si no existen, y su contraseña se guarda con BCrypt. Cambiar después la contraseña en `.env` no modifica una cuenta ya creada.

## Seguridad

La API no guarda sesión: cada petición lleva un JWT en `Authorization: Bearer <token>`, del que se validan firma, expiración y emisor.

| Ruta | Acceso |
| --- | --- |
| `POST /api/auth/login` | Pública |
| `GET /swagger-ui.html`, `/swagger-ui/**`, `/v3/api-docs`, `/v3/api-docs/swagger-config` | Pública |
| `POST /api/courses` | Permiso `courses:write` |
| `POST /api/students` | Permiso `students:write` |
| `POST /api/students/{id}/courses` | Permiso `enrollments:write` |
| Todas las demás | Cualquier token válido |

Cada usuario tiene un rol (`roles`) y cada rol agrupa permisos (`role_permissions`). `ADMIN` tiene los tres permisos de escritura; `STUDENT` no tiene ninguno y solo puede consultar.

Al iniciar sesión, los permisos del rol se copian al token. Las reglas usan `hasAuthority` con el permiso, no con el rol: un token con rol `ADMIN` sin `courses:write` también recibe 403. Un cambio de permisos se aplica en el siguiente inicio de sesión.

### Obtener un token

```sh
set -a; . ./.env; set +a

TOKEN=$(curl -s -X POST http://localhost:8080/api/auth/login \
  -H 'Content-Type: application/json' \
  -d "{\"username\":\"$ADMIN_USERNAME\",\"password\":\"$ADMIN_PASSWORD\"}" \
  | sed -E 's/.*"accessToken":"([^"]+)".*/\1/')
```

Para probar el 403, repite la petición con `STUDENT_USERNAME` y `STUDENT_PASSWORD`. En Swagger, pega el token en **Authorize**.

### Evidencia

[`seguridad.http`](seguridad.http) contiene las peticiones y las respuestas observadas: acceso válido (201), 401 y 403. Se ejecuta con el cliente HTTP de IntelliJ:

1. Copia `http-client.private.env.example.json` a `http-client.private.env.json` y complétalo con las mismas credenciales de `.env`. Git ignora la copia.

2. Abre `seguridad.http`, elige el entorno `local` en **Run with** y ejecuta todas las peticiones. Los dos inicios de sesión guardan los tokens que usan las demás.

## Ejemplos

```sh
curl -X POST http://localhost:8080/api/students -H "Authorization: Bearer $TOKEN" -H 'Content-Type: application/json' -d '{"carne":"2026001","nombre":"Ana","correo":"ana@example.com"}'
curl -X POST http://localhost:8080/api/courses -H "Authorization: Bearer $TOKEN" -H 'Content-Type: application/json' -d '{"codigo":"MAT1","nombre":"Matemática","cupo":30}'
curl http://localhost:8080/api/courses -H "Authorization: Bearer $TOKEN"
curl -X POST http://localhost:8080/api/students/1/courses -H "Authorization: Bearer $TOKEN" -H 'Content-Type: application/json' -d '{"courseId":1}'
curl http://localhost:8080/api/students/1/courses -H "Authorization: Bearer $TOKEN"
curl 'http://localhost:8080/api/courses/MAT1/students?from=2026-01-01&to=2026-12-31' -H "Authorization: Bearer $TOKEN"
```

El intervalo de fechas es inclusivo y debe indicarse en formato ISO `AAAA-MM-DD`. Un curso inexistente responde 404; sin coincidencias se devuelve `[]`.

Todos los errores usan Problem Details (`application/problem+json`) con `type`, `title`, `status`, `detail`, `instance`, `code` y `timestamp`. Los de validación de campos agregan `errors`.

| Estado | Código | Significado |
| --- | --- | --- |
| 400 | VALIDATION_ERROR | Entrada inválida |
| 401 | UNAUTHENTICATED | Token ausente, vencido o inválido |
| 401 | INVALID_CREDENTIALS | Usuario o contraseña incorrectos |
| 403 | ACCESS_DENIED | El token no incluye el permiso exigido |
| 404 | RESOURCE_NOT_FOUND | Recurso o ruta inexistente |
| 405 | METHOD_NOT_ALLOWED | Método no permitido |
| 409 | DUPLICATE_RESOURCE | Carné, correo o código repetido |
| 409 | COURSE_ALREADY_ASSIGNED | Curso ya asignado |
| 409 | COURSE_FULL | Curso sin cupo |
| 500 | INTERNAL_ERROR | Error interno |

## Arquitectura

Monolito modular con Spring Modulith. Cada módulo (`auth`, `student`, `course`, `enrollment`) sigue la misma estructura:

```
<modulo>/
├── package-info.java        módulo y dependencias permitidas
├── domain/models/           modelos de dominio
├── application/
│   ├── api/                 contratos públicos para otros módulos
│   ├── <Modulo>Api.java     implementación de esos contratos
│   └── port/out/            puertos de salida (repositorios, hash, tokens)
├── usecases/<caso>/
│   ├── application/         Command, Result y UseCase
│   └── http/                Endpoint, Request, Response y HttpMapper
└── infrastructure/
    └── persistence/         adapters, entities, mappers y repositories
```

Flujo de una petición: endpoint → caso de uso → puerto de salida → adaptador JPA → PostgreSQL. Un módulo solo puede usar `application/api` de otro y el módulo `shared`; `ModularityTests` lo verifica.

## Pruebas

`./mvnw test -Dtest=PermissionSecurityTests` verifica la cadena de seguridad sin base de datos: permiso presente (201), permiso ausente con rol `ADMIN` (403) y token ausente, vencido, de otro emisor o firmado con otra clave (401). `./mvnw test` requiere además PostgreSQL y las variables de `.env`.
