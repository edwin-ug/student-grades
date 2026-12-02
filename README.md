# Student Grades REST API

A lightweight RESTful backend service built with Java, Spring Boot, Spring Data JPA, and an H2 in-memory database for managing student records and computing grade averages.

---

## Features

- Persistent relational storage using Spring Data JPA and H2
- Computed grade average (`getAverage()`) exposed in JSON responses
- Standard HTTP semantics across CRUD endpoints (`200 OK`, `201 Created`, `204 No Content`, `404 Not Found`)
- Automatic primary key generation (`@GeneratedValue(strategy = GenerationType.IDENTITY)`)

---

## Technology Stack

- Language: Java 21
- Framework: Spring Boot
- Persistence: Spring Data JPA, Hibernate
- Database: H2 In-Memory Database
- Build Tool: Apache Maven

---

## API Endpoints

### 1. List All Students
- Endpoint: `GET /students`
- Response: `200 OK` with JSON array of students

### 2. Get Student by ID
- Endpoint: `GET /students/{id}`
- Response: `200 OK` if found, `404 Not Found` otherwise

### 3. Add a Student
- Endpoint: `POST /students`
- Request Body:
```json
{
  "name": "Edwin Komagum",
  "grades": [90, 85, 99]
}
```
- Response: `201 Created` with the saved student record and generated `id`

### 4. Delete a Student
- Endpoint: `DELETE /students/{id}`
- Response: `204 No Content`

---

## Running Locally

```bash
./mvnw spring-boot:run
```

The application starts on `http://localhost:8080`.

---

## Author

- Edwin Komagum
- GitHub: [github.com/edwin-ug](https://github.com/edwin-ug)
- LinkedIn: [linkedin.com/in/edwin-ug](https://www.linkedin.com/in/edwin-ug)
