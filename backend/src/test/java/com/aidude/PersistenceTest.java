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

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

@Testcontainers
@ActiveProfiles("test")
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.NONE)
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
}
