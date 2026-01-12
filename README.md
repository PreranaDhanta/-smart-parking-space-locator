# Smart Parking Space Locator

A Spring Boot application for managing smart parking spaces.

## Features

- List available parking spots
- Park a vehicle (assign spot and create ticket)
- Unpark a vehicle (free spot and close ticket)
- View parking status
- Web UI for easy interaction
- REST API with Swagger documentation

## Technologies Used

- Java 17
- Spring Boot 3.2.0
- Spring Data JPA
- MySQL (or H2 for testing)
- Thymeleaf (for UI)
- Swagger/OpenAPI (for API documentation)

## Prerequisites

- Java 17 or higher
- Maven 3.6+
- MySQL 8.0+ (or use H2 for simplicity)

## Setup

1. Clone the repository
2. Configure database in `src/main/resources/application.properties`
3. Run `mvn clean install`
4. Run `mvn spring-boot:run`

## Database Configuration

For MySQL:
```properties
spring.datasource.url=jdbc:mysql://localhost:3306/smart_parking?createDatabaseIfNotExist=true
spring.datasource.username=root
spring.datasource.password=password
```

For H2 (in-memory):
```properties
spring.datasource.url=jdbc:h2:mem:testdb
spring.datasource.driver-class-name=org.h2.Driver
spring.jpa.database-platform=org.hibernate.dialect.H2Dialect
```

## API Endpoints

- `GET /api/parking/available` - Get available spots
- `POST /api/parking/park` - Park a vehicle
- `POST /api/parking/unpark/{vehicleNumber}` - Unpark a vehicle
- `GET /api/parking/status` - Get parking status

## Swagger Documentation

Access API docs at: `http://localhost:8080/swagger-ui.html`

## Web UI

Access the web interface at: `http://localhost:8080`

## Sample Data

The application initializes with 10 car spots and 5 bike spots on startup.

## Building and Running

```bash
mvn clean install
mvn spring-boot:run
```

## Testing

Run tests with:
```bash
mvn test
