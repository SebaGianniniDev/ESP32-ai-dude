# Backend

Desde backend con JDK 21 ejecutar `.\mvnw.cmd clean verify` en Windows o `sh mvnw clean verify` en Linux. El Wrapper descarga Maven 3.10.3. La primera compilación requiere acceso a Maven Central. El resultado es target/ai-dude-backend-0.0.1-SNAPSHOT.jar.

Las pruebas actuales son unitarias, de configuración parcial y de arquitectura. No requieren Docker, credenciales ni servicios externos. El arranque completo requiere la configuración de PostgreSQL prevista para fase 4. Consultar el [informe técnico](../docs/collaboration/TECHNICAL_REPORT.md).
