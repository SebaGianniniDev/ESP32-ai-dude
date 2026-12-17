# Retrospectiva del Sprint 0 · Fundación

17 de diciembre de 2026 · 17 de 18 actividades verificadas. El sprint sigue abierto hasta publicar y comprobar el tag anotado v0.0.1.

## Objetivos y resultados

El objetivo era construir una base que pudiera compilarse, arrancar y demostrar sus límites sin hardware ni APIs de IA pagas. El [PR #1](https://github.com/SebaGianniniDev/ESP32-ai-dude/pull/1) integró la fundación en main mediante `de1130d00e8d4b8a365fc38c7758d030f2e2c16f`. La [CI de main](https://github.com/SebaGianniniDev/ESP32-ai-dude/actions/runs/50058563708) terminó con éxito. La versión propuesta identifica este hito técnico. Sigue pendiente preparar el producto para producción.

## Arquitectura y decisiones

Un único JAR con Java 21, Maven Wrapper y Spring Boot 4.1.3 agrupa dos módulos funcionales. Spring Modulith y ArchUnit comprueban su encapsulamiento. En llm, el router selecciona por identificador entre proveedores compatibles con texto. Sin candidatos devuelve una selección vacía. En security, el backend deniega toda acción. El proveedor simulado queda en pruebas y Spring AI solo aporta gestión de versiones.

PostgreSQL 17.12 y pgvector 1.0.0 comparten un digest fijado en Compose y Testcontainers. JDBC y Flyway permiten verificar persistencia con una única migración para habilitar vector. Se adoptó UTC para JVM y persistencia. Actuator expone únicamente salud en localhost. Ver [registro de decisiones](../adr/README.md).

## Pruebas y evidencia

- Windows y [Linux en GitHub Actions](https://github.com/SebaGianniniDev/ESP32-ai-dude/actions/runs/49640960956/job/152891438785) ejecutaron 14 pruebas sin errores, fallos ni omisiones sobre la fundación. Dos verifican arquitectura, cuatro el router, dos permisos y configuración y seis persistencia, UTC y HTTP.
- Dos arranques locales separados por un reinicio de PostgreSQL conservaron la única fila de V1, su fecha y su checksum. La prueba de integración usó una base desechable independiente.
- Al bloquear conexiones exclusivamente en aidude_test se observó HTTP 200 UP → 503 DOWN → 200 UP. Las rutas de gestión no autorizadas devolvieron 404. [Evidencia detallada](../collaboration/TECHNICAL_REPORT.md).

## Incidencias y lecciones

| Incidencia | Resolución | Práctica a conservar |
|---|---|---|
| JDBC envió un alias horario de Windows rechazado por PostgreSQL | UTC en Surefire y en el comando de arranque | Verificar la zona efectiva en JVM y sesión JDBC. |
| Una prueba quedó fuera de la ruta de Maven | Reubicarla y revisar el recuento de Surefire | Exigir informes de arquitectura y persistencia en CI. |
| Actuator incluía nombres de grupos | Desactivar sondas adicionales | Comprobar el cuerpo exacto y las rutas que deben permanecer ocultas. |
| wget falló antes de compilar al descargar Maven | Reintentar el mismo SHA con éxito | Distinguir fallos de descarga de fallos de código. La causa original quedó sin confirmar. |

## Deuda técnica

El rol local administra la base. Para producción se necesitan privilegios separados, autenticación, gestión de secretos y recuperación de respaldos comprobada. Revisar Tomcat 11.0.30 al renovar el parent, el BOM de Spring AI 2.0.3 antes de integrar clientes y la instrumentación dinámica de Mockito antes de actualizar Java. Solo se probó la imagen en amd64.

## Recomendaciones para Sprint 1

Cuando el propietario lo autorice, acordar primero el contrato de conversación y el comportamiento sin proveedores. Conservar pruebas con dobles antes de integrar adaptadores. Definir consentimiento, límites de uso y tratamiento de errores antes de enviar texto a terceros. Mantener la denegación de herramientas y la separación de los SDK respecto del dominio.
