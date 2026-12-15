# Entrega de fase 4 · 2026-12-15

Rama chore/sprint-0-bootstrap, base 3ead872 auditada favorablemente. Revisión favorable. El propietario autorizó las fases 5 y 6 una vez publicado el checkpoint de persistencia.

PostgreSQL 17.12 y vector 1.0.0 operativos en 127.0.0.1:5433. Volumen aidude_postgres_data conservado y .env local ignorado. Backend detenido tras dos arranques completos en Windows. No regenerar la clave de un volumen existente.

Leer AGENTS.md, contexto, sprint, [instrucciones](../../infrastructure/README.md), [resultados](TECHNICAL_REPORT.md) y [pendientes](OPEN_QUESTIONS.md). Desde backend usar JDK 21 con UTC para el JAR. El Wrapper ya aplica UTC a las pruebas. Clean verify pasó 11 de 11. La única tabla pública es el historial Flyway. No se implementó fase 5.
