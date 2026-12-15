# Pendientes · 2026-12-15

## Auditoría independiente tras la revisión arquitectónica favorable
- ¿Se ratifican el BOM de Spring AI 2.0.3 y la excepción Tomcat 11.0.30 documentados en ADR-003 y ADR-019?
- ¿Se acepta la prioridad lexicográfica fija por ID y el resultado vacío sin proveedores? El contrato actual solo decide compatibilidad de texto.
- Revisar la actualización del JDK 21.0.9 instalado antes de un despliegue. No se modificaron herramientas globales.

## Antes de fases posteriores
- Autorizar por separado la fase 4 y validar versión exacta y digest de PostgreSQL 17 con pgvector, permisos de migración y configuración local y de pruebas.
- Confirmar la ejecución de mvnw en Linux en la fase de CI. El checkpoint prepara el script con modo 100755.
- Antes de habilitar herramientas definir identidad, destino, argumentos, caducidad y aprobación. La política actual siempre deniega.
- Licencia y visibilidad quedan en manos del propietario. Sin cambios.
