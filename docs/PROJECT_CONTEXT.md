# Contexto técnico del proyecto
AI Dude combina asistente personal con voz y memoria y agente autónomo MCP. El ESP32 es interfaz opcional, no requisito del núcleo. Repositorio ESP32-ai-dude, rama principal main y rama de fundación chore/sprint-0-bootstrap. Desarrollo Java 21 y Docker en Windows, ambos verificados; Maven Wrapper 3.3.4 generado y verificado con Maven 3.10.3. Docker hello-world satisfactorio; Compose y Testcontainers pendientes de prueba real. No se necesita pagar APIs para Sprint 0.

Acuerdos: monolito modular, MCP independiente del proveedor, memoria propia, seguridad desde backend, software antes que hardware. Aprobados Spring AI solo BOM, Spring Modulith, PostgreSQL 17 con pgvector, JDBC y Flyway. React/TypeScript sigue como candidato. Licencia y visibilidad definitiva pendientes. No incluir datos privados en este documento público.

Flujo: propietario aprueba decisiones y PR; ChatGPT arquitectura/revisión; Codex implementación y pruebas. Fuente de verdad técnica: documentos versionados y evidencias de pruebas. Sprint activo: docs/sprints/sprint-00.md.

## Corte del 2026-12-15
Fases 1–3 con revisión arquitectónica favorable y auditoría independiente de código pendiente. Un JAR en backend con configuración properties, contratos puros en llm y security, selección determinística y denegación total. Ver [entrega](collaboration/HANDOFF.md), [evidencia](collaboration/TECHNICAL_REPORT.md) y [pendientes](collaboration/OPEN_QUESTIONS.md). No iniciar fase 4 sin autorización. Los ADR 003, 004, 007, 009, 010 y 018–020 detallan decisiones y cambios.

## Estado vigente · fase 4 · 2026-12-15
La auditoría de 3ead872 fue favorable. El propietario aceptó provisionalmente Spring AI BOM 2.0.3 y Tomcat 11.0.30 y mantiene el router y la política de permisos. La autorización de fase 4 reemplaza la pausa anterior. Compose y Testcontainers verificados con PostgreSQL 17.12 y vector 1.0.0. Perfil local con .env explícito, perfil test aislado. Ver instrucciones de UTC en [infraestructura](../infrastructure/README.md). Dos arranques completos y 11 pruebas exitosas. Esperar revisión antes de fase 5.

## Fases 5 y 6 · 2026-12-15
Checkpoint de persistencia publicado en 009ca9b. Autorizadas e implementadas salud y CI. ADR-021 establece UTC. Puerto local 8090 configurable con AIDUDE_HTTP_PORT. Actuator limitado a health. Docker obligatorio en verify. Resultado local de 14 pruebas en el informe. Verificar Actions para el SHA publicado. Esperar aprobación para fase 7.

## Fase 7 en preparación · 2026-12-17
Auditoría arquitectónica independiente favorable de 4ad4c63. Se revisaron el workflow, Compose, propiedades, pruebas de persistencia y logs de GitHub Actions. S0-015 completada en el segundo intento del mismo SHA. El propietario autorizó el commit documental y abrir el PR hacia main. No autorizó merge, tag ni release. El sprint permanece abierto.

## Estado vigente · 2026-12-17
La auditoría independiente confirmó la integración del PR #1 por el propietario en main (de1130d) y el éxito de Actions 50058563708. S0-017 completa. S0-018 pendiente. La [retrospectiva](sprints/sprint-00-retrospective.md) documenta la fundación y sus límites. La autorización actual termina al abrir el PR documental. El sprint permanece abierto.

## Publicación verificada · 2026-12-17

Sprint 0 cerrado con 18/18 actividades. El PR #2 integró la documentación de cierre en main. El tag anotado v0.0.1 apunta al commit `dc23b0b6f436b0a923f5e3c0a00202dc8b6dd68d`. La [evidencia](collaboration/TECHNICAL_REPORT.md#publicación-de-v001) se registra después de etiquetar, sin modificar el hito. Se trata de una fundación técnica sin garantía de aptitud para producción. Sprint 1 no iniciado.
