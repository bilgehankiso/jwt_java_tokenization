# JWT Java Tokenization

## Project Overview

A Spring Boot REST API for generating, validating, and decoding JWTs. Generated token records are persisted
through Spring Data JPA.

## Features and Flow

- `POST /api/jwt/generate` accepts a `JwtRequest` JSON body and returns a generated token response.
- `POST /api/jwt/validate` accepts a `ValidateJwtRequest` and checks the token UUID against stored data.
- `POST /api/jwt/decode` accepts a `ValidateJwtRequest` and returns decoded token data when available.
- A global exception handler and logging aspect are included.

## Technology Stack

- Java 17 and Spring Boot 3.4.3.
- Spring Web, Spring Data JPA, Spring Security, and PostgreSQL driver.
- JJWT 0.11.5 and Springdoc OpenAPI 2.2.0.
- Maven Wrapper; no additional build system is configured.

## Repository Structure

- `src/main/java/com/example/demo/controller/`: JWT REST controller.
- `service/`, `interfaces/`, and `repository/`: token operations and persistence.
- `entity/` and `model/`: persisted token and request/response models.
- `config/` and `aspect/`: security, exception handling, and logging.
- `src/main/resources/static/`: bundled static page.
- `src/test/`: application and controller tests.

## Setup and Run

Install Java 17 and configure PostgreSQL connection properties (`spring.datasource.url`, `spring.datasource.username`,
and `spring.datasource.password`) for a local database. Do not reuse development signing credentials in
deployment. Then run:

```sh
./mvnw test
./mvnw spring-boot:run
```

## Architecture and Integrations

The controller delegates operations to `JwtService`; Spring Data JPA stores token entities in PostgreSQL.
OpenAPI/Swagger is declared by the project. The API accepts JSON request DTOs and returns JSON/text responses.

## Roadmap and Known Limitations

- The signing-key handling is implemented in the service source; production key management is not documented.
- The repository contains no deployment profile or database provisioning script.
- Controller tests cover generation, validation, and decoding; no TODO/FIXME markers were found in main source.

## Verification Required

PostgreSQL version, deployment signing-key configuration, and any external API access policy are not specified.
See [LICENSE](LICENSE) for the repository's Apache License 2.0 terms.
