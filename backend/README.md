# Backend

Java 21 en Windows. Seguir la [preparación local](../infrastructure/README.md) desde la raíz antes del arranque. Desde backend ejecutar:

```powershell
.\mvnw.cmd clean verify
java "-Duser.timezone=UTC" -jar target/ai-dude-backend-0.0.1-SNAPSHOT.jar
```

El Wrapper descarga Maven 3.10.3. Se necesita Docker para verify. PersistenceTest arranca PostgreSQL con Testcontainers, sin requerir Compose ni .env local. No hay omisión automática por ausencia de Docker. El perfil test se activa explícitamente. Las ocho pruebas anteriores siguen presentes.

El perfil predeterminado local usa spring.config.import=optional:file:../.env[.properties]. El directorio de trabajo debe ser backend para esta ruta. Spring también puede resolver POSTGRES_DB, POSTGRES_USER y POSTGRES_PASSWORD del entorno del proceso. Docker Compose no exporta variables a Java. Usar solo datos sintéticos. No se requieren credenciales de IA.

El servidor escucha en 127.0.0.1:8090 por defecto. AIDUDE_HTTP_PORT permite cambiarlo mediante el proceso o .env. El valor 0 solicita puerto dinámico. Las pruebas usan puerto dinámico y una base aislada. GET /actuator/health devuelve solo status. El indicador JDBC permite observar 200 UP, 503 DOWN y recuperación. Ver [resultados](../docs/collaboration/TECHNICAL_REPORT.md).
