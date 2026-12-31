# Tracker de candidaturas

[![CI](https://github.com/gerardvandberg/tracker-candidaturas/actions/workflows/ci.yml/badge.svg)](https://github.com/gerardvandberg/tracker-candidaturas/actions/workflows/ci.yml)

A small REST API to keep track of job applications: which company, which position, when I sent it and how it's going.
I built it to practise putting together a whole Spring Boot backend, from the database schema to tests, Docker and CI.

## Tech stack

- Java 21 and Spring Boot 4 (Web MVC, Data JPA, Validation, Actuator)
- PostgreSQL 18 with Flyway migrations
- JUnit, Mockito and Testcontainers
- Docker, Docker Compose and GitHub Actions

## Run it

All you need is Docker:

```bash
docker compose up --build
```

The API will be at http://localhost:8080/api/candidaturas

To try it out, create an application:

```bash
curl -X POST http://localhost:8080/api/candidaturas \
  -H "Content-Type: application/json" \
  -d '{"empresa": "Acme", "puesto": "Backend Developer", "estado": "ENVIADA", "fechaEnvio": "2026-01-15"}'
```

## Endpoints

| Method | Path | Description |
|---|---|---|
| POST | /api/candidaturas | Create an application |
| GET | /api/candidaturas | List applications, paginated (`page`, `size`, `sort`) and optionally filtered by `estado` |
| GET | /api/candidaturas/{id} | Get a specific application |
| GET | /api/candidaturas/estadisticas | Count applications by status |
| PUT | /api/candidaturas/{id} | Replace all the data of an application |
| PATCH | /api/candidaturas/{id}/estado | Change only its status |
| DELETE | /api/candidaturas/{id} | Delete an application |

`empresa` (company), `puesto` (position) and `estado` (status) are required. `url`, `fechaEnvio` (date sent) and `notas` (notes) are up to you.

`estado` can be `PENDIENTE` (pending), `ENVIADA` (sent), `ENTREVISTA` (interview), `OFERTA` (offer) or `RECHAZADA` (rejected).

If you send invalid data you get a `400`, and if the id doesn't exist, a `404`. Both come back as Problem Details.

## Tests

```bash
./mvnw verify
```

You'll need JDK 21, and Docker has to be running, because the integration tests use Testcontainers to spin up a real PostgreSQL database.

## Design decisions

- **Flyway instead of `ddl-auto=update`:** I'd rather have the schema in versioned SQL files than let Hibernate change it on its own. Hibernate just checks that the entities match.
- **Testcontainers instead of H2:** the tests run on the same PostgreSQL version as the app, so the migrations get tested too, and there are no surprises from H2 behaving differently.
