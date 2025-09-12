# QuickLink - URL Shortener Service

QuickLink is a robust URL shortening service built with Spring Boot, offering a simple yet powerful way to create shortened URLs. The service includes features like idempotency support and uses PostgreSQL for persistent storage.

## Features

- URL shortening with custom hash generation
- Idempotency support for API requests
- RESTful API with OpenAPI documentation
- PostgreSQL database for URL storage
- Docker support for easy development setup
- Database migrations using Flyway
- Health checks and metrics endpoints

## Tech Stack

- Java with Spring Boot
- Spring Data JPA for database operations
- PostgreSQL for data storage
- Flyway for database migrations
- SpringDoc OpenAPI for API documentation
- Docker and Docker Compose for containerization
- Spring Actuator for monitoring and metrics

## Prerequisites

- Java 17 or later
- Docker and Docker Compose (for running PostgreSQL)
- Gradle (included via Gradle wrapper)

## Getting Started

1. Clone the repository:
   ```bash
   git clone https://github.com/reuelskoshy/QuickLink.git
   cd QuickLink
   ```

2. Start the PostgreSQL database using Docker Compose:
   ```bash
   docker-compose up -d
   ```

3. Run the application:
   ```bash
   ./gradlew bootRun
   ```

   The application will start on `http://localhost:8080`

## Configuration

The application can be configured using environment variables:

- `SPRING_DATASOURCE_URL` - PostgreSQL database URL (default: `jdbc:postgresql://localhost:5432/quicklink`)
- `SPRING_DATASOURCE_USERNAME` - Database username (default: `quicklink`)
- `SPRING_DATASOURCE_PASSWORD` - Database password (default: `quicklink`)
- `PUBLIC_BASE` - Public base URL for shortened links (default: `http://localhost:8080`)

## API Documentation

Once the application is running, you can access the OpenAPI documentation at:
- Swagger UI: `http://localhost:8080/swagger-ui.html`
- OpenAPI JSON: `http://localhost:8080/v3/api-docs`

## Monitoring

The application exposes several actuator endpoints for monitoring:

- Health check: `http://localhost:8080/actuator/health`
- Metrics: `http://localhost:8080/actuator/metrics`
- Info: `http://localhost:8080/actuator/info`

## Database Migrations

Database migrations are handled automatically by Flyway when the application starts. Migration files are located in `src/main/resources/db/migration/`.

## Development

To set up the development environment:

1. Ensure you have Java 17+ installed
2. Clone the repository
3. Start PostgreSQL using Docker Compose
4. Import the project into your IDE
5. Run the application using Gradle or your IDE

## Building

To build the application:

```bash
./gradlew clean build
```

## Testing

To run the tests:

```bash
./gradlew test
```

## License

[MIT License](LICENSE)
