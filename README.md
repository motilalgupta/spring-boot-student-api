# Spring Boot Student API

A simple Spring Boot REST API demonstrating layered architecture using Controller, Service, and Repository components with Dependency Injection.

## Project Structure

```text
src/main/java/org/example/bootpo02
│
├── controller
│   └── StudentController.java
│
├── service
│   └── StudentService.java
│
├── repo
│   └── StudentRepo.java
│
└── BootPo02Application.java
```

## Architecture Flow

Controller → Service → Repository

- Controller handles HTTP requests.
- Service contains business logic.
- Repository provides data access.
- Spring Boot manages dependencies using Dependency Injection.

## API Endpoint

### Get Student Data

```http
GET /welcome
```

### Response

```text
Hello Motilal
```

## Technologies Used

- Java 25
- Spring Boot
- Spring Web
- Maven

## Running the Application

Clone the repository:

```bash
git clone <repository-url>
```

Navigate to the project:

```bash
cd spring-boot-student-api
```

Run the application:

```bash
mvn spring-boot:run
```

Open in browser:

```text
http://localhost:8080/welcome
```

## Features

- REST API Development
- Dependency Injection
- Layered Architecture
- Spring Stereotype Annotations
- Controller-Service-Repository Pattern

## Author

Motilal Gupta
