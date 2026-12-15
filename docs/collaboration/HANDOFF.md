# Entrega de Sprint 0 · 2026-12-15

Rama exclusiva `chore/sprint-0-bootstrap`. Base 962d7b2. Revisión arquitectónica favorable de fases 1–3. Checkpoint para auditoría independiente en GitHub. Detenerse hasta que el propietario autorice continuar.

- Leer AGENTS.md, contexto, sprint, [informe](TECHNICAL_REPORT.md) y [pendientes](OPEN_QUESTIONS.md). Confirmar rama y conservar cambios locales.
- Desde backend con JDK 21 ejecutar `.\mvnw.cmd clean verify` en Windows. El checkpoint pasó 8 pruebas con clean verify, sin omisiones. El JAR no inicia sin configuración JDBC.
- Revisar ADR 003, 004, 007, 009, 010 y 018–020. Los paquetes llm y security contienen los únicos contratos. La selección vacía y la denegación de toda acción son intencionales.
- La próxima fase autorizable es persistencia. No se implementaron Compose, migraciones, integración, health personalizado, CI ni publicación.
