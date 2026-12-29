# Inscripción de estudiantes y cursos

API con Java 21, Spring Boot, PostgreSQL y migraciones Flyway. Se requiere Docker con Compose.

## Inicio

1. Copia `.env.example` a `.env` y completa los valores vacíos (ver [Variables](#variables)). El archivo `.env` es privado y no debe subirse a Git.
2. Ejecuta `docker compose up -d`. Compose descarga la imagen publicada; no compila el código.
3. Swagger está disponible en http://localhost:8080/swagger-ui.html.

PostgreSQL guarda los datos en el volumen `postgres_data`. `docker compose down` detiene los servicios sin borrar ese volumen. Eliminar el volumen borra los datos.

Flyway crea el esquema automáticamente al iniciar; Hibernate valida que las entidades coincidan con él. La asignación guarda la fecha en la zona America/Guatemala y descuenta un lugar dentro de la misma transacción.

## Variables

| Variable | Uso |
| --- | --- |
| `DATABASE_URL`, `POSTGRES_DB`, `DATABASE_USER`, `DATABASE_PASSWORD` | Conexión a PostgreSQL |
| `APP_PORT` | Puerto publicado por Docker Compose |
| `APP_IMAGE_TAG` | Etiqueta de la imagen (por defecto `1.0.0`) |
| `SPRING_PROFILES_ACTIVE` | `json` activa el log JSON (valor por defecto en Compose) |
| `JWT_SECRET` | Clave de firma HS256, de al menos 32 bytes: `openssl rand -hex 32` |
| `JWT_ISSUER`, `JWT_EXPIRATION` | Emisor exigido y vigencia del token (opcionales) |
| `ADMIN_USERNAME`, `ADMIN_PASSWORD` | Cuenta inicial con rol `ADMIN` |
| `STUDENT_USERNAME`, `STUDENT_PASSWORD` | Cuenta inicial con rol `STUDENT` |

Las cuentas se crean al arrancar, solo si no existen, y su contraseña se guarda con BCrypt. Cambiar después la contraseña en `.env` no modifica una cuenta ya creada.

## Imagen, log y health check

### Imagen publicada

| Imagen | Etiquetas |
| --- | --- |
| [`luisbaquiax/estudiante-asignacion`](https://hub.docker.com/r/luisbaquiax/estudiante-asignacion) | `1.0.0`, `latest` |

El `Dockerfile` es multi-stage: compila con Maven y ejecuta solo el JAR sobre un JRE Alpine, con el usuario `app` (UID 10001), no root. `docker-compose.yml` usa `image:` sin `build:`, con health check para PostgreSQL y para la aplicación; la aplicación espera a que la base esté sana.

![Repositorio luisbaquiax/estudiante-asignacion en Docker Hub con la etiqueta 1.0.0](evidencia/evidencia_dockerhub.png)

El contenedor corre con el usuario `app`:

![docker compose exec app id muestra uid=10001(app)](evidencia/usuario_no_root.png)

```sh
docker compose pull                 # descarga luisbaquiax/estudiante-asignacion:1.0.0
docker compose up -d
docker compose ps                   # ambos servicios deben aparecer como (healthy)
curl http://localhost:8080/actuator/health
docker compose logs -f app          # log JSON
```

Para construir y publicar una versión nueva:

```sh
docker build -t luisbaquiax/estudiante-asignacion:1.0.0 -t luisbaquiax/estudiante-asignacion:latest .
docker push luisbaquiax/estudiante-asignacion:1.0.0
docker push luisbaquiax/estudiante-asignacion:latest
```

### Health check

Actuator expone solo `GET /actuator/health`, que es público y no muestra detalles ni componentes. Si PostgreSQL no responde, devuelve 503 con `{"status":"DOWN"}`. Cualquier otra ruta de `/actuator` responde 401 sin token y 404 con token.

Respuesta observada con `docker compose`:

```http
HTTP/1.1 200
X-Correlation-Id: 709e8009-9824-4b4f-9925-dafee2adb62e
Content-Type: application/vnd.spring-boot.actuator.v3+json

{"status":"UP"}
```

![curl a /actuator/health responde {"status":"UP"}](evidencia/actuador_health.png)

Sin token, `/actuator/env` responde 401 en Problem Details, con su `correlationId`:

![curl -i a /actuator/env responde 401 Problem Details](evidencia/actuador_env.png)

### Log JSON

Con el perfil `json` cada línea es un objeto JSON en formato [ECS](https://www.elastic.co/guide/en/ecs/current/index.html). Sin ese perfil, el log es de texto.

Cada petición recibe un identificador `correlationId`. Si el cliente envía un UUID en `X-Correlation-Id`, se reutiliza; si no, se genera uno nuevo. El identificador aparece en la cabecera de respuesta, en el campo `correlationId` de los errores y en cada línea de log de la petición. Al terminar la petición se registran método, ruta, código y duración; nunca cuerpos, parámetros de consulta ni cabeceras, así que contraseñas y tokens no llegan al log. Las consultas a `/actuator/health` no se registran, para no llenar el log con el health check.

Arranque de la aplicación con el perfil `json` (`docker compose logs app`):

![Log JSON del arranque con service.name y service.version](evidencia/logs_json.png)

Fragmento observado del mismo log, tras `GET /api/courses` sin token con `X-Correlation-Id: 3f1c2b9e-7d4a-4c1e-9b2a-5e6f7a8b9c0d` y un inicio de sesión con contraseña incorrecta:

```json
{"@timestamp":"2026-12-29T21:31:23.141704336Z","log":{"level":"INFO","logger":"com.luisbaquiax.estudianteasignacion.shared.infrastructure.web.CorrelationIdFilter"},"process":{"pid":1,"thread":{"name":"http-nio-8080-exec-1"}},"service":{"name":"estudiante-asignacion","version":"1.0.0"},"message":"GET /api/courses -> 401 (2 ms)","correlationId":"3f1c2b9e-7d4a-4c1e-9b2a-5e6f7a8b9c0d","http":{"method":"GET","status":401},"url":{"path":"/api/courses"},"duration":{"ms":2},"ecs":{"version":"8.11"}}
{"@timestamp":"2026-12-29T21:31:23.228872758Z","log":{"level":"INFO","logger":"com.luisbaquiax.estudianteasignacion.shared.infrastructure.web.CorrelationIdFilter"},"process":{"pid":1,"thread":{"name":"http-nio-8080-exec-3"}},"service":{"name":"estudiante-asignacion","version":"1.0.0"},"message":"POST /api/auth/login -> 401 (77 ms)","correlationId":"8f3a8998-f85d-4ab8-8f5f-17a40ea32303","http":{"method":"POST","status":401},"url":{"path":"/api/auth/login"},"duration":{"ms":77},"ecs":{"version":"8.11"}}
```

El error del inicio de sesión lleva el mismo identificador que su línea de log:

```json
{"detail":"Usuario o contraseña incorrectos","instance":"/api/auth/login","status":401,"title":"Unauthorized","type":"urn:estudianteasignacion:problem:invalid-credentials","code":"INVALID_CREDENTIALS","timestamp":"2026-12-29T21:31:23.225929037Z","correlationId":"8f3a8998-f85d-4ab8-8f5f-17a40ea32303"}
```

## Seguridad

La API no guarda sesión: cada petición lleva un JWT en `Authorization: Bearer <token>`, del que se validan firma, expiración y emisor.

| Ruta | Acceso |
| --- | --- |
| `POST /api/auth/login` | Pública |
| `GET /actuator/health` | Pública |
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

Todos los errores usan Problem Details (`application/problem+json`) con `type`, `title`, `status`, `detail`, `instance`, `code`, `timestamp` y `correlationId`. Los de validación de campos agregan `errors`.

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

`./mvnw test -Dtest=PermissionSecurityTests` verifica la cadena de seguridad sin base de datos: permiso presente (201), permiso ausente con rol `ADMIN` (403) y token ausente, vencido, de otro emisor o firmado con otra clave (401). `CorrelationIdFilterTests` tampoco necesita base de datos. `./mvnw test` requiere además PostgreSQL y las variables de `.env`: incluye `ActuatorExposureTests`, que comprueba que el health check es público y sin detalles y que ningún otro endpoint de Actuator está expuesto.
