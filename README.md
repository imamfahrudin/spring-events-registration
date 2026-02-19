# Spring Events Registration

[![GitHub](https://img.shields.io/badge/GitHub-Repo-blue)](https://github.com/imamfahrudin/spring-events-registration)
[![Java](https://img.shields.io/badge/Java-21-orange)](https://openjdk.java.net/)
[![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.5.10-brightgreen)](https://spring.io/projects/spring-boot)
[![Maven](https://img.shields.io/badge/Maven-3.9.0-blue)](https://maven.apache.org/)
[![Docker](https://img.shields.io/badge/Docker-Ready-blue)](https://www.docker.com/)
[![License: MIT](https://img.shields.io/badge/License-MIT-yellow.svg)](LICENSE)

A demo project that shows how to decouple side-effects from core logic using Spring Application Events.
When a user registers the application performs three responsibilities in a decoupled way:

1. Persist the user (core logic)
2. "Send" a welcome email (side effect — handled by a listener)
3. Notify admin (side effect — handled by another listener)

## Features

- Event-driven / decoupled design using Spring Application Events
- Service layer publishes events; listeners handle side-effects (no email/admin logic in service)
- Simple REST API for registration
- H2 in-memory database for easy demo/testing
- OpenAPI (Swagger UI) for interactive API exploration
- Docker-ready with Dockerfile + docker-compose

## Technologies

- **Java 21**
- **Spring Boot 3.5.10**
- **Spring Web MVC**
- **Spring Data JPA**
- **H2 Database** (in-memory)
- **SpringDoc OpenAPI** (swagger-ui)
- **Lombok**
- **Maven**

## API Endpoints

| Method | Endpoint | Description |
|--------|----------|-------------|
| `POST` | `/api/registration/register` | Register a new user (accepts User JSON) |

## Getting Started

### Prerequisites

- Java 21 or higher
- Maven 3.6+
- Docker (optional, for containerized run)

### Running Locally

1. Clone the repository:
   ```bash
   git clone https://github.com/imamfahrudin/spring-events-registration.git
   ```
2. Navigate to the project directory:
   ```bash
   cd spring-events-registration
   ```
3. Run with Maven:
   ```bash
   mvn spring-boot:run
   ```
4. Access the application at http://localhost:8080
5. H2 Console: http://localhost:8080/h2-console (JDBC URL: `jdbc:h2:mem:testdb`)
6. Swagger UI: http://localhost:8080/swagger-ui.html

### Running with Docker

1. Build and run with Docker Compose:
   ```bash
   docker-compose up --build
   ```
2. Access the application at http://localhost:8080

### Building

```bash
mvn clean package
```

### Testing

Run the test suite with Maven:

```bash
mvn test
```

## Project Structure

```
spring-events-registration/
├── src/
│   ├── main/
│   │   ├── java/com/imamfahrudin/registration/
│   │   │   ├── SpringEventsRegistrationApplication.java
│   │   │   ├── controller/        # REST controllers (RegistrationController)
│   │   │   ├── entity/            # JPA entities (User)
│   │   │   ├── event/             # Application event classes (UserRegisteredEvent)
│   │   │   ├── listener/          # Event listeners (EmailListener, AdminListener)
│   │   │   ├── repository/        # Spring Data repositories (UserRepository)
│   │   │   └── service/           # Services that publish events (UserService)
│   │   └── resources/             # application.properties
├── pom.xml
├── Dockerfile
├── docker-compose.yml
├── README.md
└── LICENSE
```

## Event-driven Features

This project demonstrates how to decouple side-effects from core business logic using Spring Events:

- Publisher: `UserService` saves the `User` entity and publishes `UserRegisteredEvent` via
  `ApplicationEventPublisher`.
- Listeners: `EmailListener` and `AdminListener` handle welcome email and admin notification respectively.
- The service layer contains only persistence + event publishing (no direct email/notification code).

### Example event listener signature

```java
@Component
public class EmailListener {
    @EventListener
    public void handleUserRegistration(UserRegisteredEvent event) { ... }
}
```

## API Examples

### Register User
```bash
POST /api/registration/register
Content-Type: application/json

{
  "email": "alice@example.com",
  "name": "Alice"
}
```

Console output (expected):

- User saved to DB.
- >> EMAIL SERVICE: Sending welcome email to alice@example.com
- >> ADMIN ALERT: New user registered: Alice

## Contributing

### Commit Message Conventions

This project follows conventional commit format. All commit messages must start with `<type>:` where type is one of:

- `feat`: A new feature
- `fix`: A bug fix
- `docs`: Documentation only changes
- `style`: Changes that do not affect the meaning of the code (white-space, formatting, etc.)
- `refactor`: A code change that neither fixes a bug nor adds a feature
- `test`: Adding missing tests or correcting existing tests
- `chore`: Changes to the build process or auxiliary tools

**Examples:**
- `feat: add event listener for audit logging`
- `fix: prevent duplicate user registration`
- `docs: update README with API examples`
- `test: add unit tests for UserService`

## License

This project is licensed under the MIT License - see the [LICENSE](LICENSE) file for details.

Copyright (c) 2026 Mukhammad Imam Fahrudin
