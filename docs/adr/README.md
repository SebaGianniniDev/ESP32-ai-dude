# Registro de decisiones
| ID | Decisión | Estado |
|---|---|---|
| ADR-001 | Monolito modular en lugar de microservicios | Acordada |
| ADR-002 | Java 21 | Acordada |
| ADR-003 | Spring AI | Propuesta |
| ADR-004 | PostgreSQL y pgvector | Propuesta |
| ADR-005 | MCP Host independiente | Acordada |
| ADR-006 | Arquitectura local/nube | Acordada |
| ADR-007 | Separar desarrollo y producción | Propuesta |
| ADR-008 | Autorización desde backend | Acordada |
| ADR-009 | Monorepositorio | Propuesta |
| ADR-010 | Documentación versionada | Propuesta |
| ADR-011 | Secretos fuera de Git | Propuesta |
| ADR-012 | Maven Wrapper | Adoptada |
| ADR-013 | Windows como entorno inicial | Adoptada |
| ADR-014 | Docker con WSL2 | Validación básica realizada |
| ADR-015 | Aislar dependencias Python | Propuesta |
| ADR-016 | Sin modelos locales en Sprint 0 | Adoptada |
| ADR-017 | Posponer cambios al servidor objetivo | Adoptada |

Contexto: recursos limitados y necesidad de independencia de proveedores. Alternativas descartadas inicialmente: microservicios, entrenamiento desde cero, modelos grandes en el servidor y dependencia directa del MCP de un proveedor. Consecuencias: menor complejidad operativa, necesidad de límites modulares y adaptadores, dependencia de Internet para inferencia remota. Registrar ADRs individuales para decisiones nuevas o revisadas con contexto, alternativas y consecuencias.
