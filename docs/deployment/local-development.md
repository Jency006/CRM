# Local Development

## Prerequisites

- Docker Desktop with Compose v2
- Java 21 and Maven 3.9+ for direct backend development
- Node.js 20.19+ and npm for direct frontend development

## Start the Complete Stack

Copy [.env.example](../../.env.example) to `.env` and change the sample values if needed.

```powershell
docker compose up --build
```

Verify:

- Frontend: http://localhost:4200
- Backend health: http://localhost:8080/actuator/health
- Swagger: http://localhost:8080/swagger-ui.html
- PostgreSQL: localhost:5432

Stop and remove containers:

```powershell
docker compose down
```

Remove containers and the local database volume:

```powershell
docker compose down -v
```
