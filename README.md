# EjercicioEstudiantes03

API de inscripción de estudiantes y asignación de cursos, con Java 21, Spring Boot y PostgreSQL.

El proyecto está en [`EstudianteAsignacion/`](EstudianteAsignacion/). Su [README](EstudianteAsignacion/README.md) explica cómo levantarlo, sus variables y sus endpoints.

## Ejercicios

| Ejercicio | Dónde está la evidencia |
| --- | --- |
| E4: autorización por permiso (acceso válido, 401 y 403) | [Seguridad](EstudianteAsignacion/README.md#seguridad) y [`seguridad.http`](EstudianteAsignacion/seguridad.http) |
| E5: imagen publicada, log JSON y health check | [Imagen, log y health check](EstudianteAsignacion/README.md#imagen-log-y-health-check) y [capturas](EstudianteAsignacion/evidencia/) |

## Inicio rápido

```sh
cd EstudianteAsignacion
cp .env.example .env        # completa los valores vacíos
docker compose up -d        # descarga luisbaquiax/estudiante-asignacion:1.0.0
curl http://localhost:8080/actuator/health
```
