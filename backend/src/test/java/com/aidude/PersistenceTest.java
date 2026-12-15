package com.aidude;

import com.github.dockerjava.api.model.ExposedPort;
import com.github.dockerjava.api.model.Ports;
import org.flywaydb.core.Flyway;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.DynamicPropertyRegistry;
import org.springframework.test.context.DynamicPropertySource;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;
import org.testcontainers.postgresql.PostgreSQLContainer;
import org.testcontainers.utility.DockerImageName;

import com.zaxxer.hikari.HikariDataSource;
import org.springframework.boot.test.web.server.LocalServerPort;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;
import java.time.ZoneId;
import java.time.ZoneOffset;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

@Testcontainers
@ActiveProfiles("test")
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class PersistenceTest {
    // Match the pgvector 1.0.0-pg17-trixie index pinned in compose.yaml.
    private static final DockerImageName IMAGE = DockerImageName
            .parse("pgvector/pgvector@sha256:5b07d56d9dff59b4dcfa6bb385f1870c9c4a2f30389bab4444e8d361e0739061")
            .asCompatibleSubstituteFor("postgres");

    @Container
    static final PostgreSQLContainer postgres = new PostgreSQLContainer(IMAGE)
            .withDatabaseName("aidude_test")
            .withUsername("aidude_test")
            .withPassword(UUID.randomUUID().toString())
            .withCreateContainerCmdModifier(command -> command.getHostConfig().withPortBindings(
                    new Ports(ExposedPort.tcp(5432), Ports.Binding.bindIp("127.0.0.1"))));

    @DynamicPropertySource
    static void database(DynamicPropertyRegistry registry) {
        registry.add("spring.datasource.url", postgres::getJdbcUrl);
        registry.add("spring.datasource.username", postgres::getUsername);
        registry.add("spring.datasource.password", postgres::getPassword);
        registry.add("spring.flyway.url", postgres::getJdbcUrl);
        registry.add("spring.flyway.user", postgres::getUsername);
        registry.add("spring.flyway.password", postgres::getPassword);
    }

    @Test
    void connectsToIsolatedPostgres17(@Autowired JdbcTemplate jdbc) {
        assertEquals("aidude_test", jdbc.queryForObject("select current_database()", String.class));
        assertEquals("aidude_test", jdbc.queryForObject("select current_user", String.class));
        assertEquals(17, jdbc.queryForObject("show server_version_num", Integer.class) / 10000);
        assertNotEquals(5433, postgres.getMappedPort(5432));
    }

    @Test
    void installsVector(@Autowired JdbcTemplate jdbc) {
        assertEquals("1.0.0", jdbc.queryForObject(
                "select extversion from pg_extension where extname = 'vector'", String.class));
        assertEquals(2, jdbc.queryForObject("select vector_dims('[1,2]'::vector)", Integer.class));
    }

    @Test
    void validatesHistoryAndDoesNotRepeatV1(@Autowired JdbcTemplate jdbc, @Autowired Flyway flyway) {
        flyway.validate();
        assertEquals(0, flyway.migrate().migrationsExecuted);
        assertEquals(1, jdbc.queryForObject("""
                select count(*) from flyway_schema_history
                where version = '1' and script = 'V1__enable_pgvector.sql' and success
                """, Integer.class));
    }

    @Test
    void usesUtcForJvmAndJdbcSession(@Autowired JdbcTemplate jdbc) {
        assertEquals(ZoneOffset.UTC, ZoneId.systemDefault().normalized());
        assertEquals(ZoneOffset.UTC, ZoneId.of(jdbc.queryForObject("show timezone", String.class)).normalized());
    }

    @Test
    void reportsDatabaseLossAndRecovery(@LocalServerPort int port,
                                        @Autowired HikariDataSource pool) throws Exception {
        assertHealth(port, 200, "UP");
        try {
            allowTestConnections(false);
            pool.getHikariPoolMXBean().softEvictConnections();
            assertHealth(port, 503, "DOWN");
        } finally {
            allowTestConnections(true);
        }
        assertHealth(port, 200, "UP");
    }

    private static void allowTestConnections(boolean allow) throws Exception {
        // Only the disposable container's maintenance database can execute this command.
        var result = postgres.execInContainer("psql", "-X", "-v", "ON_ERROR_STOP=1",
                "-U", postgres.getUsername(), "-d", "postgres", "-c",
                "ALTER DATABASE aidude_test ALLOW_CONNECTIONS " + allow);
        assertEquals(0, result.getExitCode(), result.getStderr());
    }

    private static void assertHealth(int port, int code, String status) throws Exception {
        var response = get(port, "/actuator/health");
        assertEquals(code, response.statusCode());
        assertEquals("{\"status\":\"" + status + "\"}", response.body());
        System.out.printf("HEALTH_CHECK HTTP %d %s%n", code, status);
    }

    @Test
    void hidesManagementDetails(@LocalServerPort int port) throws Exception {
        for (var path : new String[]{"/actuator", "/actuator/env", "/actuator/configprops",
                "/actuator/beans", "/actuator/metrics", "/actuator/health/db", "/actuator/health/liveness",
                "/actuator/health/readiness"}) {
            assertEquals(404, get(port, path).statusCode(), path);
        }
    }

    private static HttpResponse<String> get(int port, String path) throws Exception {
        var request = HttpRequest.newBuilder(URI.create("http://127.0.0.1:" + port + path))
                .timeout(Duration.ofSeconds(12)).GET().build();
        try (var client = HttpClient.newBuilder().proxy(HttpClient.Builder.NO_PROXY).build()) {
            return client.send(request, HttpResponse.BodyHandlers.ofString());
        }
    }
}
