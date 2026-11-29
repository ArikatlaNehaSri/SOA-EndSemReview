# EduPulse — SOA backend

This backend extends the supplied React EduPulse portal with independently deployable Spring Boot services and PostgreSQL persistence.

## Architecture

- **API Gateway** (`:8080`) routes `/api/students/**`, `/api/attendance/**`, `/api/records/**`, and `/api/auth/**`.
- **Student Service** (`:8081` internally) provides student CRUD.
- **Attendance Service** (`:8082` internally) provides attendance CRUD.
- **Academic Records Service** (`:8083` internally) provides academic-record CRUD.
- **Auth Service** (`:8084` internally) issues a signed one-hour JWT for the configured demo administrator.
- **PostgreSQL 16** persists the student, attendance, and academic-record tables.

## Start with Docker

Prerequisites: Docker Desktop with Compose.

1. Copy `.env.example` to `.env` and change every sample password/secret.
2. From this `backend` directory run:

   ```bash
   docker compose up --build
   ```

3. Gateway is available at `http://localhost:8080`; health endpoints are available at each service's `/actuator/health` on its internal port from within Docker. PostgreSQL is exposed on `localhost:5432` for local inspection.
4. Stop with `Ctrl+C`, then `docker compose down`. To remove the local database volume too, use `docker compose down -v` (destructive).

The first start compiles each Spring Boot service in a container. Database tables are created/updated by JPA for local development. For production, replace `ddl-auto: update` with Flyway/Liquibase migrations and per-service database roles.

## API examples

### Login and get a JWT

```bash
curl -i -X POST http://localhost:8080/api/auth/login \
  -H 'Content-Type: application/json' \
  -d '{"username":"admin@edupulse.local","password":"ChangeMe123!"}'
```

The response contains `accessToken`, `tokenType`, `expiresIn`, and a demo user object. The credentials above are defaults for local development only; override them with environment variables before use.

### Create a student

```bash
curl -i -X POST http://localhost:8080/api/students \
  -H 'Content-Type: application/json' \
  -d '{"studentCode":"EP2026001","name":"Asha Rao","email":"asha@example.edu","department":"CSE","academicYear":3,"cgpa":8.7,"attendancePercentage":92.5}'
```

### List and fetch students

```bash
curl http://localhost:8080/api/students
curl http://localhost:8080/api/students/1
```

### Update and delete

```bash
curl -X PUT http://localhost:8080/api/students/1 -H 'Content-Type: application/json' \
  -d '{"studentCode":"EP2026001","name":"Asha Rao","email":"asha@example.edu","department":"CSE","academicYear":3,"cgpa":9.0,"attendancePercentage":94}'
curl -i -X DELETE http://localhost:8080/api/students/1
```

### Attendance

```bash
curl -X POST http://localhost:8080/api/attendance -H 'Content-Type: application/json' \
  -d '{"studentCode":"EP2026001","attendanceDate":"2026-10-27","status":"PRESENT","courseCode":"CS301","markedBy":"faculty01"}'
curl http://localhost:8080/api/attendance
```

### Academic records

```bash
curl -X POST http://localhost:8080/api/records -H 'Content-Type: application/json' \
  -d '{"studentCode":"EP2026001","courseCode":"CS301","courseName":"Database Systems","score":91,"grade":"A","semester":"5"}'
curl http://localhost:8080/api/records
```

## Run services without Docker (optional)

Install JDK 17+, Maven 3.9+, and PostgreSQL. Create database `edupulse` and set `SPRING_DATASOURCE_URL`, `SPRING_DATASOURCE_USERNAME`, and `SPRING_DATASOURCE_PASSWORD` as needed. From `backend/`, run one service at a time:

```bash
mvn -pl student-service -am spring-boot:run
mvn -pl attendance-service -am spring-boot:run
mvn -pl records-service -am spring-boot:run
mvn -pl auth-service -am spring-boot:run
mvn -pl gateway -am spring-boot:run
```

Run each in a separate terminal. When running locally, the gateway defaults to service URLs on localhost ports 8081–8084.

## Important security and integration notes

This is a runnable development baseline, not a production security certification. The auth service signs a JWT, but the gateway does **not yet enforce/verify that JWT on downstream requests**, and CRUD services are currently open for local development. Before exposing it outside a trusted local environment, add gateway JWT verification and role-based authorization, request validation, rate limiting, audit logging, secrets management, database migrations/backups, and service-specific database permissions. Do not deploy the default credentials or default JWT secret.

The supplied React app is preserved. Its current contexts still use browser localStorage/demo data; this backend is independently runnable and testable through the gateway, but the UI contexts have not yet been switched to use these APIs. Use the API examples above to verify backend behavior.
