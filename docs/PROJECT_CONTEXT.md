# Contexto técnico del proyecto
AI Dude combina asistente personal con voz y memoria y agente autónomo MCP. El ESP32 es interfaz opcional, no requisito del núcleo. Repositorio ESP32-ai-dude, rama principal main y rama de fundación chore/sprint-0-bootstrap. Desarrollo Java 21 y Docker en Windows, ambos verificados; Maven Wrapper previsto, todavía no generado. Docker hello-world satisfactorio; Compose y Testcontainers pendientes de prueba real. No se necesita pagar APIs para Sprint 0.

Acuerdos: monolito modular, MCP independiente del proveedor, memoria propia, seguridad desde backend, software antes que hardware. Candidatos: Spring AI, Spring Modulith, PostgreSQL/pgvector, React/TypeScript. Versiones exactas, licencia y visibilidad definitiva pendientes. No incluir datos privados en este documento público.

Flujo: propietario aprueba decisiones y PR; ChatGPT arquitectura/revisión; Codex implementación y pruebas. Fuente de verdad técnica: documentos versionados y evidencias de pruebas. Sprint activo: docs/sprints/sprint-00.md.
