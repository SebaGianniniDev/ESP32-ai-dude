# Sprint 0 — Fundación
Objetivo v0.0.1. Estado cerrado el 2026-12-17 · 18/18 actividades verificadas. Evidencia: auditoría de Java/Git, Docker hello-world, repositorio clonado e inicializado y rama de trabajo verificada.

- [x] S0-001 Verificar herramientas
- [x] S0-002 Validar Java y estrategia Maven (Wrapper verificado en S0-007)
- [x] S0-003 Validar Docker/WSL a nivel básico
- [x] S0-004 Crear repositorio GitHub
- [x] S0-005 Estructura monorepo (directorios iniciales y un proyecto Maven, ADR-009)
- [x] S0-006 Documentación inicial (auditoría y documentos de colaboración)
- [x] S0-007 Generar Spring Boot
- [x] S0-008 Configurar modularidad
- [x] S0-009 PostgreSQL y pgvector
- [x] S0-010 Flyway
- [x] S0-011 Configuración de entorno
- [x] S0-012 Contratos fundamentales
- [x] S0-013 Health endpoint
- [x] S0-014 Pruebas
- [x] S0-015 GitHub Actions
- [x] S0-016 ADRs (índice histórico y ocho ADR individuales)
- [x] S0-017 Pull Request de fundación
- [x] S0-018 Tag v0.0.1

Aceptación: wrapper verify exitoso, Compose/PostgreSQL funcional, migraciones verificadas, health UP, límites modulares comprobados, CI exitosa, PR aprobado y tag publicado. Sin APIs pagas ni hardware obligatorio.

## Evidencia del 2026-12-15
S0-005, 006 y 016 se acreditan con la estructura, los documentos de colaboración y el índice ADR. S0-007 comprende la generación y empaquetado del JAR. El arranque completo queda bloqueado por falta de URL JDBC. S0-008 y 012 se verifican con las pruebas de módulos, contratos y políticas. S0-011 y 014 tienen trabajo parcial. Los perfiles y las pruebas aisladas no prueban persistencia ni integración. Ver [registro técnico](../collaboration/TECHNICAL_REPORT.md). Se requiere revisión del propietario antes de fase 4.

## Checkpoint de fases 1–3 · 2026-12-15
Revisión arquitectónica favorable. Maven Wrapper clean verify pasó 8 de 8 pruebas sin omisiones. Se mantienen 10 de 18 tareas completas. S0-011 y S0-014 siguen parciales. Arranque pendiente de persistencia funcional. Próximo paso autorizado tras publicar la rama de trabajo: auditoría independiente del código en GitHub. Sin avance a fase 4.

## Fase 4 · 2026-12-15
Tras auditoría favorable de 3ead872 se autorizó solo persistencia. S0-009, 010 y 011 verificados con Compose, V1, perfiles local y test, dos arranques y reinicio sin duplicación. 13 de 18 tareas completas. S0-014 sigue parcial con 11 pruebas aprobadas, pendientes las verificaciones posteriores. S0-013, 015, 017 y 018 abiertos. [Evidencia](../collaboration/TECHNICAL_REPORT.md). Esperar revisión.

## Checkpoint de persistencia
Revisión favorable y nueva verificación limpia con 11 pruebas aprobadas. Se conservan 13 de 18 tareas completas. Las fases 5 y 6 requieren publicación exitosa de este checkpoint.

## Fases 5 y 6 · 2026-12-15
S0-013 y S0-014 verificados por HTTP y 14 pruebas locales. 15/18 al preparar el checkpoint. S0-015 implementada, pendiente de evidencia del run remoto de este commit antes de marcarla completa. S0-017 y S0-018 pendientes de fase 7, no autorizada.

## Evidencia posterior al push
S0-015 verificada en [GitHub Actions, intento 2](https://github.com/SebaGianniniDev/ESP32-ai-dude/actions/runs/49640960956/job/152891438785). 16/18 completas. Solo S0-017 y S0-018 pendientes. El 2026-12-17 se autorizó preparar la fase 7 hasta la apertura del PR.

## Preparación de fase 7 · 2026-12-17
Auditoría independiente favorable del código 4ad4c63. El corte documental anterior a abrir el PR conserva 16/18 tareas verificadas. S0-017 pasa a revisión al abrir el PR y requiere aprobación del propietario. S0-018 requiere publicar v0.0.1 sobre el resultado de la integración autorizada. Mantener abierto el sprint hasta el merge y la publicación del tag.

## Integración de la fundación · 2026-12-17
S0-017 completada. El propietario integró el [PR #1](https://github.com/SebaGianniniDev/ESP32-ai-dude/pull/1) en main con `de1130d00e8d4b8a365fc38c7758d030f2e2c16f`. [CI de main exitosa](https://github.com/SebaGianniniDev/ESP32-ai-dude/actions/runs/50058563708). 17/18 actividades verificadas. [Retrospectiva](sprint-00-retrospective.md). Sprint abierto. S0-018 solo se completa después de verificar el tag remoto.

## Cierre definitivo · 2026-12-17

El propietario integró el [PR #2](https://github.com/SebaGianniniDev/ESP32-ai-dude/pull/2) en main. S0-018 se completó al verificar en origin el [tag anotado v0.0.1](https://github.com/SebaGianniniDev/ESP32-ai-dude/tree/v0.0.1) sobre `dc23b0b6f436b0a923f5e3c0a00202dc8b6dd68d`. Sprint 0 cerrado con 18/18 actividades. Las anotaciones anteriores reflejan el estado de cada etapa. Ver [constancia técnica](../collaboration/TECHNICAL_REPORT.md#publicación-de-v001).
