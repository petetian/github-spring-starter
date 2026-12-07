# GitHub Copilot SDK with Spring Boot

A minimal REST API using the official GitHub Copilot SDK for Java 2.0.0 (`com.microsoft:copilot-sdk`) with Spring Boot 4.2.0.

## Prerequisites

- JDK 25 to build and run this project
- GitHub Copilot CLI, installed and authenticated (currently installed version: 1.0.122)

Verify/update the CLI before starting the application:

```powershell
copilot --version
copilot update
copilot
```

## Run in PowerShell

```powershell
.\mvnw.cmd spring-boot:run
```

Send a chat request:

```powershell
Invoke-RestMethod -Method Post `
  -Uri http://localhost:8080/api/copilot/chat `
  -ContentType application/json `
  -Body '{"prompt":"Explain Java records in one sentence."}'
```

The endpoint accepts a non-blank `prompt` of up to 20,000 characters and returns JSON with a `content` field:

```json
{"content":"The assistant's response."}
```

Each request creates a new session, waits for an assistant response, and closes the session. Conversation history is not shared between requests. Copilot permission requests are rejected by default, preventing prompts from authorizing tool actions.

The application uses `CODING_AGENT` mode and spawns the Copilot CLI over stdio, using `copilot` from PATH unless a custom CLI path is configured.

## Configuration

No model is configured by default; the application uses the Copilot CLI's default model.

```properties
# Optional path when copilot is not available on PATH.
github.copilot.cli-path=C:/path/to/copilot.exe

# Timeout for waiting for an assistant response; defaults to 60 seconds.
github.copilot.timeout=60s
```

Run tests with `./mvnw test` (macOS/Linux) or `.\mvnw.cmd test` (Windows).

## License

Licensed under the [MIT License](LICENSE).