# Informe técnico · Sprint 0 · 2026-12-15

## Alcance y archivos
Base 962d7b2 en chore/sprint-0-bootstrap. Se conservó backend/README.md y se actualizó junto con README.md, AGENTS.md, ARCHITECTURE.md, CHANGELOG.md, docs/PROJECT_CONTEXT.md, docs/sprints/sprint-00.md y docs/adr/README.md. Nuevos ADR 003, 004, 007, 009, 010, 018, 019 y 020 y tres documentos en docs/collaboration.

Backend ensamblado directamente con POM y scripts oficiales de Wrapper en lugar de extraer un proyecto Initializr sobre los archivos existentes. Nuevos pom.xml, mvnw, mvnw.cmd, .mvn/wrapper/maven-wrapper.properties y src con AiDudeApplication, propiedades comunes, local y test. El perfil test tiene recursos propios y se activa explícitamente en el contexto parcial.

En llm se crearon AiProvider, AiRequest, AiResponse, ModelCapabilities, ModelRouter, DeterministicModelRouter y RouterConfiguration. En security se crearon PermissionEvaluator, DenyAllPermissionEvaluator y PermissionConfiguration. FakeProvider solo existe en pruebas. Las cuatro clases de prueba se detallan abajo.

## Resolución y seguridad
JDK Oracle 21.0.9, Maven 3.10.3, Wrapper only-script 3.3.4, Boot 4.1.3, Framework 7.0.11, Modulith 2.1.3, ArchUnit 1.4.2, PostgreSQL JDBC 42.7.14, Flyway 12.4.0 y Testcontainers 2.0.5. El motor PostgreSQL 17 y pgvector todavía no se ejecutaron.

Se consultaron metadatos y distribuciones en [Maven Central](https://repo.maven.apache.org/maven2/). curl.exe y Get-FileHash confirmaron SHA-512 del ZIP de Maven y se fijó su SHA-256 en el Wrapper. El archivo SHA-256 remoto de Maven y el SHA-512 del ZIP del Wrapper devolvieron 404. Para los scripts se comparó el SHA-1 publicado, que solo aporta una comprobación básica de integridad. No se validaron firmas PGP.

El BOM de Spring AI pasó de 2.0.2 a 2.0.3 por [CVE-2026-59338](https://spring.io/security/cve-2026-59338). El Tomcat embebido gestionado por Boot pasó de 11.0.27 a 11.0.30 por [avisos de Apache](https://tomcat.apache.org/security-11.html). Revisión dirigida, sin análisis exhaustivo de vulnerabilidades. El BOM no añade clientes reales. La compatibilidad de proveedores sigue pendiente.

## Comandos y resultados
PowerShell en Windows, comandos Maven desde backend. No se usaron opciones para omitir pruebas.

| Comando | Evidencia |
|---|---|
| `git status -sb`, `git log -1 --oneline`, `java -version` | Rama correcta, estado inicial limpio, 962d7b2, Java 21.0.9. |
| `.\mvnw.cmd -v` | Maven 3.10.3 con JDK 21.0.9. |
| `.\mvnw.cmd -B -ntp dependency:tree -DoutputFile=target/tree.txt` | Falló por separación del argumento .txt en PowerShell. |
| `.\mvnw.cmd -B -ntp dependency:tree` | Éxito con salida redirigida. Tomcat 11.0.27 inicial. |
| `.\mvnw.cmd -B -ntp verify` | Primera ejecución exitosa con 7 pruebas y JAR reempaquetado. |
| `.\mvnw.cmd -B -ntp clean verify dependency:tree` | Éxito con Tomcat 11.0.30 y 7 pruebas. La prueba nueva de cableado estaba fuera de src/test y se corrigió su ubicación. |
| `jar tf target/ai-dude-backend-0.0.1-SNAPSHOT.jar` | Contiene propiedades comunes y locales y Tomcat 11.0.30. No contiene FakeProvider ni bibliotecas Spring AI. |
| `java -jar target/ai-dude-backend-0.0.1-SNAPSHOT.jar --server.port=0` | Falló al configurar DataSource por falta de URL JDBC. No se sustituyó PostgreSQL ni se desactivó la autoconfiguración. |
| `.\mvnw.cmd -B -ntp verify` | Última ejecución con la prueba reubicada. BUILD SUCCESS, 8 pruebas, 0 fallos, 0 errores, 0 omitidas. |

ArchitectureTest (2) verifica módulos, ciclos, accesos y dependencias de contratos. RouterTest (4) cubre orden, compatibilidad, ausencia, identificadores, validación y representación de datos. PermissionTest (1) comprueba denegación. PolicyWiringTest (1) carga solo la configuración de las políticas sin proveedores. Los informes locales están en backend/target/surefire-reports.

## Límites
El build no acredita arranque completo. Persistencia real, migraciones, salud, integración y CI permanecen abiertas. No se utilizaron claves, datos personales o servicios de inferencia. Sin cambios de licencia, visibilidad, main o servidor. Ver [pendientes](OPEN_QUESTIONS.md).

## Checkpoint para auditoría independiente · 2026-12-15
Revisión arquitectónica favorable. Base local y remota 962d7b2 en chore/sprint-0-bootstrap. Revisión de 8 archivos modificados y 34 nuevos mediante git status, git diff --check e inspección de contenido. La búsqueda por patrones en los 42 archivos no detectó credenciales, datos personales ni secretos. Se revisaron coincidencias en checksum, scripts del Wrapper y nombres de pruebas.

Desde backend, `.\mvnw.cmd -B -ntp clean verify` finalizó con BUILD SUCCESS y código 0 en 46,532 s. ArchitectureTest 2, RouterTest 4, PolicyWiringTest 1 y PermissionTest 1. Total 8, sin errores, fallos ni omisiones. ADR-003 y ADR-019 coinciden con el POM para Spring AI BOM 2.0.3 y Tomcat 11.0.30. Revisar la excepción al actualizar Boot.

El checkpoint no repitió el arranque completo. Sigue pendiente por falta de persistencia funcional. No hay pruebas de integración con PostgreSQL ni autorización para iniciar fase 4.
