# AI Dude

Personal AI assistant and autonomous agent with independent MCP integration, persistent memory, multi-provider inference and future ESP32 voice/IoT interfaces.

**Status:** Sprint 0 — foundation; backend JAR available after verification. Run PostgreSQL 17 with pgvector using [local Compose setup](infrastructure/README.md), then start the backend from Windows. Docker is required for integration tests.

## Documentation
- [Architecture](ARCHITECTURE.md)
- [Development agent rules](AGENTS.md)
- [Roadmap](ROADMAP.md)
- [Security](SECURITY.md)
- [Project context](docs/PROJECT_CONTEXT.md)
- [Sprint 0](docs/sprints/sprint-00.md)
- [Contributing](CONTRIBUTING.md)

## Development prerequisites
Java 21, Git, Docker with Compose, and an IDE. Use the Maven Wrapper in backend. Node.js is needed for the future frontend. No paid API keys are required for Sprint 0.

See [backend verification](backend/README.md) and [handoff](docs/collaboration/HANDOFF.md). License pending; no open-source license has been granted yet.

## Sprint 0 verification
From backend run `./mvnw -B -ntp clean verify` on Linux or `.\mvnw.cmd -B -ntp clean verify` in PowerShell with Java 21 and Docker. CI runs the same build on relevant pushes and pull requests. No provider credentials required. [Local startup](backend/README.md) uses UTC and http://127.0.0.1:8090/actuator/health by default. Override AIDUDE_HTTP_PORT if needed. Health reports status only.
