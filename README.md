# Employee Management System

A Spring Boot REST API project implementing enterprise-level backend concepts.

## Features

- CRUD Operations
- DTO Layer
- Validation
- Global Exception Handling
- Duplicate Email Validation
- Java 8 Stream API
- Spring Security
- JWT Authentication
- MySQL Database Integration

## Technologies Used

- Java 8+
- Spring Boot
- Spring Data JPA
- Spring Security
- JWT
- MySQL
- Maven
- Postman

## Authentication

JWT-based authentication protects all APIs except `/auth/login`.

### Login API

POST `/auth/login`

```json
{
  "username": "admin",
  "password": "admin123"
}
