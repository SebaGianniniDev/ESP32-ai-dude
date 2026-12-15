# PostgreSQL local en Docker

Desde la raíz en PowerShell con Docker Desktop en modo Linux, JDK 21 y 5433 libre. El backend se ejecuta en Windows. Solo PostgreSQL corre en Compose.

## Primera inicialización

Si ya existe .env, conservarlo. En una instalación nueva crear una clave hexadecimal aleatoria local sin imprimirla.

```powershell
if (Test-Path .env) { throw 'Ya existe .env' }
$key = [Convert]::ToHexString([Security.Cryptography.RandomNumberGenerator]::GetBytes(32))
(Get-Content -Raw .env.example).Replace('POSTGRES_PASSWORD=', "POSTGRES_PASSWORD=$key") |
    Set-Content -Encoding ascii -NoNewline .env
Remove-Variable key
git check-ignore .env
```

Usar PowerShell 7.2 o superior con .NET 6 o superior para este ejemplo. Restringir el acceso al archivo. Mantener POSTGRES_DB=aidude y POSTGRES_USER=aidude. Usar líneas CLAVE=valor sin comillas ni interpolaciones para que Compose y Java interpreten igual el archivo. Las variables de proceso tienen prioridad. No mezclar valores viejos de sesión. No publicar .env, docker inspect completo ni la salida expandida de compose config.

## Operación diaria

```powershell
docker compose config --quiet
docker compose up -d --wait
docker compose ps
Set-Location backend
.\mvnw.cmd clean verify
java "-Duser.timezone=UTC" -jar target/ai-dude-backend-0.0.1-SNAPSHOT.jar
```

UTC evita que JDBC envíe el alias America/Buenos_Aires rechazado por la imagen. Surefire aplica la misma opción a su JVM. El último comando usa 127.0.0.1:8090. Para pedir un puerto libre establecer AIDUDE_HTTP_PORT=0. La base utiliza Etc/UTC. Ver ADR-021. Terminar con Ctrl+C. Al arrancar desde backend, el perfil local importa expresamente ../.env como properties. Compose interpola .env desde la raíz de manera independiente. También se pueden proporcionar las tres variables directamente al proceso Java. El perfil test no importa ese archivo. Las pruebas de persistencia usan Testcontainers con una base y un puerto propios. Requieren Docker aun si Compose está detenido.

Desde la raíz, después del primer arranque, consultar la versión y la historia sin imprimir credenciales.

```powershell
docker compose exec -T postgres psql -U aidude -d aidude -c "SELECT extversion FROM pg_extension WHERE extname='vector'; SELECT version,script,checksum,success FROM flyway_schema_history;"
docker compose restart postgres
docker compose up -d --wait
```

Repetir el arranque y la consulta. Para detener la base conservando el volumen usar `docker compose stop postgres`. El volumen aidude_postgres_data se monta en /var/lib/postgresql/data. Las variables de inicialización solo crean usuario, clave y base al inicializar un volumen vacío. Cambiar el archivo después no rota la contraseña del rol. No borrar el volumen para solucionar problemas de autenticación.

## Procedencia y privilegios

[pgvector/pgvector](https://github.com/pgvector/pgvector#docker) publica la imagen en [Docker Hub](https://hub.docker.com/r/pgvector/pgvector). La etiqueta 1.0.0-pg17-trixie se fijó por digest de índice en Compose y PersistenceTest. Revisar ambos juntos cuando se actualice. Ver [ADR-004](../docs/adr/ADR-004.md).

En desarrollo POSTGRES_USER crea un superusuario de la instancia. Permite que Flyway habilite vector en una base nueva. El contenedor de pruebas es independiente. Fuera de desarrollo, un administrador debe instalar la extensión en un esquema protegido, separar el rol de migraciones del rol de aplicación y conceder al segundo solo CONNECT, USAGE y permisos DML necesarios sin privilegios administrativos ni DDL. Ver [CREATE EXTENSION](https://www.postgresql.org/docs/17/sql-createextension.html).
