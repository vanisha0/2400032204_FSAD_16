# University Course Management API

A Spring Boot REST API to manage university course data with full CRUD support.

## Tech Stack
- Java 17
- Spring Boot 3.2.0
- Spring Web (no database — uses in-memory HashMap)
- Bean Validation (jakarta.validation)

---

## How to Run

```bash
# 1. unzip the project
# 2. cd into the folder
cd university-course-api

# 3. build and run
./mvnw spring-boot:run
```

Server starts at: `http://localhost:8080`

---

## API Endpoints

| Method | URL | Description |
|--------|-----|-------------|
| GET | /courses | Get all courses |
| GET | /courses/{id} | Get course by ID |
| POST | /courses | Add a new course |
| PUT | /courses/{id} | Update a course |
| DELETE | /courses/{id} | Delete a course |
| GET | /courses/search/{title} | Search courses by title |

---

## Postman Test Cases

### 1. GET all courses (valid)
```
GET http://localhost:8080/courses
Expected: 200 OK — list of 3 preloaded courses
```

### 2. GET course by ID (valid)
```
GET http://localhost:8080/courses/1
Expected: 200 OK — course with id 1
```

### 3. GET course by ID (invalid)
```
GET http://localhost:8080/courses/999
Expected: 404 NOT_FOUND — { "message": "No course found with id: 999" }
```

### 4. POST — add new course (valid)
```
POST http://localhost:8080/courses
Content-Type: application/json

{
  "title": "Machine Learning",
  "duration": 14,
  "fee": 7999.0
}

Expected: 201 CREATED — course object with assigned ID
```

### 5. POST — add new course (missing title — invalid)
```
POST http://localhost:8080/courses
Content-Type: application/json

{
  "duration": 14,
  "fee": 7999.0
}

Expected: 400 BAD_REQUEST
```

### 6. PUT — update course (valid)
```
PUT http://localhost:8080/courses/1
Content-Type: application/json

{
  "title": "Java Advanced",
  "duration": 16,
  "fee": 6999.0
}

Expected: 200 OK — updated course object
```

### 7. PUT — update course (invalid ID)
```
PUT http://localhost:8080/courses/999
Content-Type: application/json

{
  "title": "Test",
  "duration": 4,
  "fee": 999.0
}

Expected: 404 NOT_FOUND
```

### 8. DELETE — delete course (valid)
```
DELETE http://localhost:8080/courses/2
Expected: 200 OK — { "message": "Course with id 2 deleted successfully." }
```

### 9. DELETE — delete course (invalid)
```
DELETE http://localhost:8080/courses/999
Expected: 404 NOT_FOUND
```

### 10. Search by title (match found)
```
GET http://localhost:8080/courses/search/java
Expected: 200 OK — list of courses containing "java" in title
```

### 11. Search by title (no match)
```
GET http://localhost:8080/courses/search/blockchain
Expected: 404 NOT_FOUND — { "message": "No courses found matching title: blockchain" }
```

---

## Project Structure

```
src/
└── main/
    └── java/com/university/courses/
        ├── CourseApplication.java       ← entry point
        ├── controller/
        │   └── CourseController.java    ← REST endpoints
        ├── service/
        │   └── CourseService.java       ← business logic
        ├── model/
        │   └── Course.java              ← Course entity
        └── exception/
            └── CourseNotFoundException.java
```
