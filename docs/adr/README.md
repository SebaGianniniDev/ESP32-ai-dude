# Registro de decisiones
| ID | Decisión | Estado |
|---|---|---|
| ADR-001 | Monolito modular en lugar de microservicios | Acordada |
| ADR-002 | Java 21 | Acordada |
| [ADR-003](ADR-003.md) | Spring AI | Aprobada |
| [ADR-004](ADR-004.md) | Persistencia | Aprobada |
| ADR-005 | MCP Host independiente | Acordada |
| ADR-006 | Arquitectura local/nube | Acordada |
| [ADR-007](ADR-007.md) | Entornos | Aprobada |
| ADR-008 | Autorización desde backend | Acordada |
| [ADR-009](ADR-009.md) | Monorepositorio | Aprobada |
| [ADR-010](ADR-010.md) | Documentación versionada | Aprobada |
| ADR-011 | Secretos fuera de Git | Propuesta |
| ADR-012 | Maven Wrapper | Adoptada |
| ADR-013 | Windows como entorno inicial | Adoptada |
| ADR-014 | Docker con WSL2 | Validación básica realizada |
| ADR-015 | Aislar dependencias Python | Propuesta |
| ADR-016 | Sin modelos locales en Sprint 0 | Adoptada |
| ADR-017 | Posponer cambios al servidor objetivo | Adoptada |
| [ADR-018](ADR-018.md) | Spring Modulith | Aprobada |
| [ADR-019](ADR-019.md) | Plataforma de construcción | Aprobada |
| [ADR-020](ADR-020.md) | Contratos y políticas iniciales | Aprobada |
| [ADR-021](ADR-021.md) | UTC, instantes y zona del usuario | Aprobada |

Contexto: recursos limitados y necesidad de independencia de proveedores. Alternativas descartadas inicialmente: microservicios, entrenamiento desde cero, modelos grandes en el servidor y dependencia directa del MCP de un proveedor. Consecuencias: menor complejidad operativa, necesidad de límites modulares y adaptadores, dependencia de Internet para inferencia remota. Registrar ADRs individuales para decisiones nuevas o revisadas con contexto, alternativas y consecuencias.

## Historial del 2026-12-15
Se aprobaron en alcance de fases 1–3 los siguientes ADR, con estado previo entre paréntesis. 003 (Propuesta), 004 (Propuesta), 007 (Propuesta), 009 (Propuesta), 010 (Propuesta), 018 (Nueva), 019 (Nueva), 020 (Nueva). Las versiones siguen sujetas a validación. El registro original permanece en 962d7b2. Los demás estados no cambian.
