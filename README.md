# Student Management REST API

Hands-on Lab Exercise 1 — Concepts: Spring REST, HTTP methods, REST architecture.

A Spring Boot application that manages student records using REST endpoints.
Data is stored in an in-memory list (no database) for this exercise.

## Tech Stack
- Java 17
- Spring Boot 3.3.5 (Spring Web)
- Maven

## Student Model
| Field | Type |
|---|---|
| studentId | int |
| studentName | String |
| department | String |
| email | String |
| marks | double |

## REST Endpoints
| Method | Endpoint | Description |
|---|---|---|
| GET | /students | Get all students |
| GET | /students/{id} | Get a student by ID |
| POST | /students | Add a new student |
| PUT | /students/{id} | Update an existing student |
| DELETE | /students/{id} | Delete a student by ID |

## How to Run
```bash
mvn spring-boot:run
```
The application starts on http://localhost:8080

## Sample Requests
Get all students:
```bash
curl http://localhost:8080/students
```

Get student by ID:
```bash
curl http://localhost:8080/students/1
```

Add a new student:
```bash
curl -X POST http://localhost:8080/students \
  -H "Content-Type: application/json" \
  -d '{"studentId":4,"studentName":"Sneha Reddy","department":"CSE","email":"sneha@example.com","marks":95.0}'
```

Update a student:
```bash
curl -X PUT http://localhost:8080/students/4 \
  -H "Content-Type: application/json" \
  -d '{"studentName":"Sneha Reddy","department":"CSE","email":"sneha@example.com","marks":97.0}'
```

Delete a student:
```bash
curl -X DELETE http://localhost:8080/students/4
```

## Author
Aryan Singh — B.Tech CSE, KL University (2027)
GitHub: https://github.com/Aryan5843194
