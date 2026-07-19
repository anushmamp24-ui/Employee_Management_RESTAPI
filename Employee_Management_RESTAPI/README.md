# Employee Management REST API

## Project Overview

Employee Management REST API is a Spring Boot application that provides CRUD operations for managing employee records. The application follows a layered architecture using Controller, Service, Repository, DTO, Entity, Exception, and Config packages. It includes validation, exception handling, MySQL database integration, and employee search functionality.

## Technology Stack

* Java 17
* Spring Boot
* Spring Data JPA
* MySQL
* Maven
* Postman

## Database Configuration

Database Name:

```sql
employeedb
```

Update the following properties in `application.properties` before running the application:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/employeedb
spring.datasource.username=root
spring.datasource.password=YOUR_PASSWORD

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
```

## Setup Instructions

### 1. Create Database

```sql
CREATE DATABASE employeedb;
```

### 2. Configure Database Credentials

Update the username and password in `application.properties`.

### 3. Run the Application

```bash
mvn spring-boot:run
```

Application will start on:

```text
http://localhost:8080
```

## API Endpoints

| Method | Endpoint                            | Description        |
| ------ | ----------------------------------- | ------------------ |
| POST   | /api/employees                      | Create Employee    |
| GET    | /api/employees                      | Get All Employees  |
| GET    | /api/employees/{id}                 | Get Employee By ID |
| PUT    | /api/employees/{id}                 | Update Employee    |
| DELETE | /api/employees/{id}                 | Delete Employee    |
| GET    | /api/employees/search?keyword=value | Search Employee    |

## Sample Request

```json
{
  "name": "Karthika",
  "email": "karthika@gmail.com",
  "phoneNumber": "4569230074",
  "department": "Engineering",
  "designation": "Junior Developer",
  "salary": 28000,
  "status": "ACTIVE"
}
```

## Features

* CRUD Operations
* DTO Pattern
* Validation using Bean Validation
* Global Exception Handling
* Unique Email Validation
* Phone Number Validation
* Automatic Created Date and Updated Date
* Employee Status Management (ACTIVE / INACTIVE)

## Bonus Feature

### Search Employees

```http
GET /api/employees/search?keyword=Engineering
```

Searches employees by employee name or department.

## Assumptions

* Email address must be unique for every employee.
* Salary must be greater than zero.
* Phone number validation accepts only valid phone numbers.
* Employee status can be ACTIVE or INACTIVE.
* MySQL server is running locally.
