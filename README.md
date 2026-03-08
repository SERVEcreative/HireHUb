# HireHub

Spring Boot application (Java 21, Maven) with MySQL.

## Requirements

- **Java 21** (JDK 21)
- **Maven 3.6+** (optional if you use the wrapper)
- **MySQL 8+**

## Database setup

1. Create the database and tables by running `src/main/resources/schema.sql` in MySQL.
2. Set `spring.datasource.username` and `spring.datasource.password` in `application.properties` if needed.

## Build & Run

```bash
# Compile
mvn compile

# Run tests
mvn test

# Run the application
mvn spring-boot:run
```

To generate the Maven Wrapper (so you can use `./mvnw` or `mvnw.cmd` without installing Maven):

```bash
mvn -N wrapper:wrapper
```

Then use `mvnw.cmd` (Windows) or `./mvnw` (Unix) instead of `mvn`.

## Project structure

- `controller/` – REST controllers
- `entity/` – JPA entities (User, UserType, JobCompany, JobLocation, JobPostActivity, JobSeekerProfile, RecruiterProfile, JobSeekerSave, JobSeekerApply, Skill)
- `repository/` – Spring Data JPA repositories
- `service/` – Business logic
- `src/main/resources/` – Config, schema.sql, static resources
- `src/test/java/com/hirehub/` – Tests

Server runs at **http://localhost:8080** by default.
