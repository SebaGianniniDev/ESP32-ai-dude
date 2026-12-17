# Changelog

## Unreleased

## [v0.0.1](https://github.com/SebaGianniniDev/ESP32-ai-dude/tree/v0.0.1) · Fundación técnica · 2026-12-17

El PR #1 se integró en main en de1130d con CI exitosa (50058563708). Tras integrar el PR #2 se publicó y verificó el tag anotado sobre `dc23b0b6f436b0a923f5e3c0a00202dc8b6dd68d`. Este hito no acredita preparación para producción.

#### Evolución de la fundación
- Repositorio inicializado y rama de fundación creada.
- Documentación inicial, reglas de desarrollo y estructura propuesta.
- 2026-12-15. Backend Maven con Wrapper, dos módulos, seis contratos, selección determinística y denegación por defecto. JAR verificado. Arranque bloqueado por configuración JDBC pendiente.
- ADR individuales y documentos de colaboración. Spring AI limitado al BOM 2.0.3 y Tomcat 11.0.30 por revisión de seguridad.
- 2026-12-15. Fase 4 resuelve el bloqueo JDBC. Compose local, PostgreSQL 17.12, vector 1.0.0, migración Flyway V1 y tres pruebas nuevas con Testcontainers. Dos arranques y reinicio sin duplicación. En ese corte quedaban pendientes salud y CI.
- 2026-12-15. Salud mínima de Actuator, puerto local configurable, ADR-021 y pruebas aisladas de UTC, exposición y recuperación JDBC. 14 pruebas locales aprobadas. Workflow de GitHub Actions agregado, sujeto a ejecución remota.
- 2026-12-17. Auditoría arquitectónica favorable de 4ad4c63. GitHub Actions confirmó las 14 pruebas y la recuperación de salud en el reintento del mismo commit tras fallar la descarga de Maven. Preparación documental de v0.0.1, aún sin publicar.
