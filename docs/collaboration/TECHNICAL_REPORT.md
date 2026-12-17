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

## Fase 4 · 2026-12-15

Base 3ead872 en chore/sprint-0-bootstrap, limpia al comenzar. Auditoría anterior favorable. Sin cambios en Java 21.0.9, Maven 3.10.3, Boot 4.1.3, Spring AI BOM 2.0.3, Tomcat 11.0.30, JDBC 42.7.14, Flyway 12.4.0 ni Testcontainers 2.0.5. Router y política de permisos intactos.

### Imagen y operación

- git status -sb, git log -1 --oneline, git check-ignore .env y consulta de listeners TCP de Windows. Puerto 5433 libre. Otro proyecto utiliza 8080, se eligió HTTP dinámico en loopback.
- docker version y docker compose version confirmaron Engine 29.3.1 linux/amd64 y Compose v5.1.1.
- docker buildx imagetools inspect pgvector/pgvector:1.0.0-pg17-trixie, docker pull de esa etiqueta y docker image inspect con campos seleccionados. [Imagen del proyecto pgvector](https://github.com/pgvector/pgvector#docker). Índice OCI pgvector/pgvector@sha256:5b07d56d9dff59b4dcfa6bb385f1870c9c4a2f30389bab4444e8d361e0739061. Manifiesto linux/amd64 sha256:daa6fb8da6420762abb3c120329cc5718851dc0eedff0e7cfbdbf88f0d3dd5a2. El índice también incluye arm64, sin ejecución en esa arquitectura.
- docker compose config -q, docker compose up -d --wait --wait-timeout 120 y docker compose ps. Servicio postgres healthy en 127.0.0.1:5433. Volumen aidude_postgres_data. Credencial generada únicamente en .env ignorado. No incluir salidas de configuración con valores expandidos.
- docker compose exec -T postgres psql -U aidude -d aidude. El catálogo reportó PostgreSQL 17.12 (Debian 17.12-1.pgdg13+1), vector 1.0.0, superuser=true y trusted=false para la extensión, y rol local administrador. Ver ADR-004 para separación de privilegios.

### Pruebas de persistencia

Desde backend, `.\mvnw.cmd -B -ntp clean verify` inicialmente terminó con BUILD FAILURE, 11 pruebas, 3 errores y 0 omisiones. El controlador envió America/Buenos_Aires. pg_timezone_names confirmó UTC y America/Argentina/Buenos_Aires, pero no ese alias. Se agregó únicamente la opción JVM UTC a Surefire y al arranque local documentado. Sin cambios globales ni de versión.

La repetición del mismo comando terminó con BUILD SUCCESS, código 0, 1 min 20 s. ArchitectureTest 2, RouterTest 4, PolicyWiringTest 1, PermissionTest 1 y PersistenceTest 3. Total 11, cero fallos, errores u omisiones. Advertencia de Mockito sobre instrumentación dinámica en JDK futuros.

PersistenceTest usa @Testcontainers sin desactivación por falta de Docker. El contenedor sirve aidude_test con rol propio y contraseña efímera. docker ps confirmó 127.0.0.1:57579 en esta ejecución. Se probaron conexión, identidad, versión mayor, vector_dims, versión de extensión, historial de V1, validate y cero migraciones al repetir migrate. Antes del primer arranque local se comprobó que to_regclass('public.flyway_schema_history') seguía siendo NULL en aidude.

### Arranque y reinicio local

Se ejecutó dos veces desde backend `java "-Duser.timezone=UTC" -jar target/ai-dude-backend-0.0.1-SNAPSHOT.jar --server.port=0` con el perfil local predeterminado y sin variables POSTGRES_* en el proceso de lanzamiento. La importación explícita de ../.env funcionó. Se comprobó el listener de Windows y se finalizaron únicamente los procesos Java de verificación.

1. Inicio en 19,297 s en 127.0.0.1:59673. Flyway aplicó una migración.
2. docker compose restart postgres y docker compose up -d --wait. Sin eliminación de volúmenes.
3. Segundo inicio en 16,977 s en 127.0.0.1:59695. Flyway validó V1 y no migró de nuevo.

Se compararon mediante psql y Compare-Object los resultados antes y después. Base y rol aidude, vector 1.0.0, vector_dims de prueba igual a 2. Una sola entrada V1__enable_pgvector.sql, rango 1, checksum -929483003, installed_on 2026-12-15 20:12:43.621962 y success=true sin cambios. La única tabla de public fue flyway_schema_history. docker compose ps final healthy para PostgreSQL. No se probó ningún endpoint HTTP. No se ejecutaron fases 5–7.

## Checkpoint de persistencia
Desde backend, `.\mvnw.cmd -B -ntp clean verify` pasó en 46,190 s con 11 pruebas, cero fallos, errores u omisiones. Se verificaron los 17 archivos de entrega, exclusión de .env, logs y target, ausencia de la credencial local y coincidencia del digest de pgvector 1.0.0-pg17-trixie en Compose y Testcontainers. Script mvnw en modo 100755.

## Fases 5 y 6 · 2026-12-15
Se confirmó en origin el commit 009ca9bc0f99a530ae0f036c309a8b388ad14f62 antes de comenzar. Se verificó 8090 disponible con los listeners de Windows. El perfil local usa AIDUDE_HTTP_PORT con valor predeterminado 8090 y el perfil test usa puerto aleatorio. El JAR se ejecutó desde backend con `java "-Duser.timezone=UTC" -jar target/ai-dude-backend-0.0.1-SNAPSHOT.jar`. Sin override escuchó en 8090 y con AIDUDE_HTTP_PORT=0 en 49242. Se detuvieron solo las JVM de verificación. SHOW TIMEZONE mediante psql informó Etc/UTC. La prueba de zona verificó UTC en JVM y JDBC.

### Evidencia HTTP y Maven
Desde backend se ejecutó `.\mvnw.cmd -B -ntp clean verify`. Primer intento con 14 pruebas, un fallo, sin omisiones. Spring Boot incluía los nombres de los grupos liveness y readiness en la respuesta. Se desactivaron las sondas y se añadió la verificación de que ambas rutas devuelven 404. Se mantuvo la comparación exacta del cuerpo.

Repetición con BUILD SUCCESS en 53,667 s, código 0. ArchitectureTest 2, RouterTest 4, PersistenceTest 6, PolicyWiringTest 1 y PermissionTest 1. Total 14 sin fallos, errores ni omisiones. El test de GET /actuator/health comprobó en orden 200 {"status":"UP"}, 503 {"status":"DOWN"} y 200 {"status":"UP"}. Para simular indisponibilidad se bloquearon conexiones únicamente a aidude_test dentro del contenedor efímero, se desalojaron las conexiones del pool y se restauró el permiso en finally. El error de conexión de Hikari durante esa ventana es esperado. Se comprobó 404 en descubrimiento, env, configprops, beans, metrics, health/db y ambas sondas. Sin cambios en PostgreSQL de desarrollo ni en su volumen.

### Automatización
GitHub Actions con ubuntu-24.04, Temurin 21, contents read, checkout sin persistir credenciales, Docker obligatorio y Wrapper 100755. git ls-remote confirmó los SHA de actions/checkout v6.1.0 y actions/setup-java v5.7.0 en los repositorios oficiales. Se comprueban informes Surefire de arquitectura y persistencia. El resultado remoto debe consultarse por SHA después del push.

Mockito emite una advertencia al adjuntar dinámicamente su agente en JDK 21. No hubo fallos por este motivo. [JEP 451](https://openjdk.org/jeps/451) anticipa restricciones futuras. Antes de actualizar el JDK evaluar el agente al inicio de la JVM de pruebas si se necesita instrumentación inline. No se silenciaron avisos ni se cambiaron dependencias.

La comprobación final del JAR local confirmó 127.0.0.1:8090, user.timezone=UTC con jcmd VM.system_properties filtrado y HTTP 200 {"status":"UP"} con curl. Docker Compose mantuvo postgres healthy en 127.0.0.1:5433.

## Validación remota de 4ad4c63ca166face7e33f8480e0bca129344180a
[Primer intento](https://github.com/SebaGianniniDev/ESP32-ai-dude/actions/runs/49640960956/job/152887429799) fallido durante la descarga de Maven 3.10.3 por wget antes de compilar. [Reintento del mismo SHA](https://github.com/SebaGianniniDev/ESP32-ai-dude/actions/runs/49640960956/job/152891438785) finalizado con success. BUILD SUCCESS, 14 pruebas, sin fallos, errores u omisiones. Los logs de Linux confirman HTTP 200 UP, 503 DOWN y 200 UP. No se modificó el workflow entre intentos.

## Auditoría independiente y preparación de fase 7 · 2026-12-17
El propietario confirmó el dictamen favorable tras revisar directamente en GitHub el workflow, Docker Compose, las propiedades, las pruebas de persistencia y los registros del run 49640960956. La descarga falló antes de compilar en el primer intento. El job 152891438785 resolvió el incidente mediante reintento sin cambiar el SHA. No se confirmó la causa de red.

git rev-parse HEAD y git ls-remote origin confirmaron 4ad4c63ca166face7e33f8480e0bca129344180a. git diff HEAD -- backend compose.yaml .github no mostró diferencias. Desde backend, `.\mvnw.cmd -B -ntp clean verify` terminó en 57,318 s con BUILD SUCCESS y 14 pruebas sin fallos, errores ni omisiones. La desconexión intencional de aidude_test verificó 200 UP, 503 DOWN y recuperación 200 UP. El job exitoso corresponde al código auditado. Los checks del PR se consultan por separado.

## Integración y auditoría independiente · 2026-12-17
GitHub confirmó el merge del [PR #1](https://github.com/SebaGianniniDev/ESP32-ai-dude/pull/1) y el estado success del [run 50058563708](https://github.com/SebaGianniniDev/ESP32-ai-dude/actions/runs/50058563708) en main. Tras git fetch --no-tags origin main, git rev-parse main origin/main devolvió el mismo commit `de1130d00e8d4b8a365fc38c7758d030f2e2c16f`. El árbol coincide con el del último commit del PR, 12a39de.

En docs/sprint-0-closure, desde backend, `.\mvnw.cmd -B -ntp clean verify` terminó con BUILD SUCCESS en 55,023 s. 14 pruebas sin fallos, errores ni omisiones. HTTP 200 UP, 503 DOWN y 200 UP con la base aislada. El SHA de integración de la fundación no determina todavía el destino de v0.0.1. Falta integrar el cierre documental y verificar la publicación autorizada.

## Publicación de v0.0.1

El 2026-12-17 GitHub confirmó el merge del [PR #2](https://github.com/SebaGianniniDev/ESP32-ai-dude/pull/2). Tras `git fetch --no-tags origin main` y `git merge --ff-only origin/main`, main ya estaba sincronizada y limpia. El árbol Git coincidió con el del commit documental 2490a3d. Antes de publicar, `git tag -l v0.0.1` y la consulta de refs/tags/v0.0.1 en origin no devolvieron referencias.

Se creó el tag con `git tag -a v0.0.1 -m "AI Dude v0.0.1 - Technical Foundation"`. Se verificó el tipo tag y se publicó únicamente esa referencia con `git -c push.followTags=false push origin v0.0.1`.

Verificación en origin el 2026-12-17 a las 10:21:54 UTC−03 mediante `git ls-remote --tags origin refs/tags/v0.0.1 'refs/tags/v0.0.1^{}'`:

| Referencia | SHA |
|---|---|
| Objeto anotado refs/tags/v0.0.1 | `13ad7c03bac5107048b68cec5e42afa07d91dbe0` |
| Commit destino refs/tags/v0.0.1^{} | [`dc23b0b6f436b0a923f5e3c0a00202dc8b6dd68d`](https://github.com/SebaGianniniDev/ESP32-ai-dude/commit/dc23b0b6f436b0a923f5e3c0a00202dc8b6dd68d) |

Ambos valores coincidieron con las referencias locales. El registro de S0-018 se prepara en una rama posterior y no cambia el destino del tag.

Verificación local del código etiquetado desde backend con `.\mvnw.cmd -B -ntp clean verify`. BUILD SUCCESS en 52,895 s. 14 pruebas sin fallos, errores ni omisiones. El escenario aislado de pérdida de conexión reprodujo 200 UP, 503 DOWN y 200 UP.
