# Arquitectura técnica — propuesta v1

## Objetivo
Asistente personal con texto, voz y memoria; agente capaz de planificar tareas y ejecutar herramientas MCP de forma independiente de GPT, Claude u otros proveedores.

## Flujo lógico
Cliente web/voz/dispositivo → API → conversación/agente → recuperación de contexto → router de modelos → proveedor → propuesta de herramienta → política/autorización → ejecutor MCP → resultado → agente. El servidor conserva el estado y controla acciones; el LLM no tiene permisos directos.

## Módulos
| Módulo | Responsabilidad |
|---|---|
| conversation | Sesiones y mensajes |
| agent | Planificación y coordinación acotada |
| llm | Contratos neutrales, adaptadores y selección de proveedor |
| memory | Recuerdos con procedencia, recuperación y eliminación |
| mcp | Host, clientes, descubrimiento y transporte |
| tool | Catálogo, validación de argumentos y ejecución |
| task | Estado persistente, cancelación, reintentos y programación |
| security | Identidad, políticas y aprobaciones |
| voice | STT/TTS intercambiables |
| device | MQTT e interfaces físicas |
| observability | Auditoría, métricas y consumo |
| shared | Tipos transversales mínimos |

Java 21, Spring Boot, Spring Modulith, Spring AI, PostgreSQL/pgvector, Flyway; React/TypeScript/Vite, Quartz, MQTT y voz se añaden por etapas. Versiones exactas pendientes de validación. Un único proceso backend al inicio; puertos de dominio independientes de SDKs. Dependencias entre módulos mediante API pública; verificar con tests de arquitectura.

## Persistencia y contratos
PostgreSQL como fuente de verdad. Entidades previstas: conversaciones, mensajes, memorias, embeddings, proveedores, consumo, servidores MCP, herramientas, ejecuciones, tareas, pasos, aprobaciones y auditoría. Migraciones Flyway. Embeddings con modelo/dimensión registrados; no mezclar espacios vectoriales. Contratos iniciales: AiProvider, ModelRouter, MemoryService, AgentOrchestrator, ToolRegistry, ToolExecutor, McpConnectionManager, PermissionEvaluator y TaskExecutor; voz en sprint posterior. Diseñar solo lo necesario para cada entrega.

## Ejecución
Estados de tarea previstos: pending, running, awaiting_approval, completed, failed, cancelled. Limitar iteraciones, tiempo, tokens y llamadas; persistir checkpoints, evitar repetir escrituras y validar aprobación ligada a argumentos exactos. No reintentar automáticamente efectos externos de resultado incierto.

## Interfaces
REST versionada /api/v1, SSE para texto, WebSocket para audio posterior, MQTT para IoT. Health de Actuator con exposición mínima. API de chat en Sprint 1; memoria en Sprint 2; MCP en Sprint 3.

## Despliegue
Desarrollo Windows/WSL2 y Docker Compose; destino Linux ligero con 4 GB RAM, aún sin pruebas de rendimiento. Modelos externos al inicio. No exponer servicios a Internet por defecto. No Kubernetes, Kafka ni modelos grandes locales inicialmente. Local-first significa control local de datos, no que la inferencia remota sea privada u offline.

## Fundación aprobada el 2026-12-15
Los ADR 003, 004, 007, 009, 010 y 018–020 concretan la propuesta anterior. Un JAR Maven en backend con Java 21, Spring Boot y Modulith. Solo llm y security tienen casos de uso en estas fases. Los paquetes raíz exponen los seis contratos del ADR-020. Los paquetes internal contienen políticas y configuración Spring. El router se construye con proveedores de texto ordenados por identificador. Sin proveedores devuelve selección vacía. Toda acción se deniega.

Spring AI se limita al BOM. PostgreSQL 17, pgvector, JDBC y Flyway son la estrategia aprobada para fase 4. Configuración en application.properties y perfiles local y test. Producción reservada. Los demás módulos, estados, entidades e interfaces de la propuesta son objetivos futuros.
