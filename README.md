# Task Management API (Java • Spring Boot • MySQL • JWT)

Production-style backend showcasing:
- Authentication with JWT (register, login)
- RESTful Task CRUD (scoped per user)
- MySQL persistence via Spring Data JPA
- Clean layered architecture (controller → service → repository → entity)
- Validation, exception handling, security best practices

## 1) Prerequisites
- Java 17+
- Maven 3.9+
- MySQL 8+
- Postman/Insomnia (optional)

## 2) Setup (Local)
```bash
git clone <github.com/kaylakyle> task-api-java-mysql   # or unzip this folder
cd task-api-java-mysql
# Update MySQL creds in src/main/resources/application.properties
mvn spring-boot:run
```

DB will be created automatically by Hibernate (DDL auto `update`). Default DB name: `task_api`.

## 3) Quick Test (with curl)
```bash
# Register
curl -X POST http://localhost:8080/api/auth/register -H "Content-Type: application/json" -d '{"email":"test@example.com","password":"secret123"}'

# Login (copy token)
curl -X POST http://localhost:8080/api/auth/login -H "Content-Type: application/json" -d '{"email":"test@example.com","password":"secret123"}'

# Create a task
curl -X POST http://localhost:8080/api/tasks -H "Authorization: Bearer <TOKEN>" -H "Content-Type: application/json" -d '{"title":"Buy milk","description":"2 litres"}'
       
# List tasks
curl -X GET "http://localhost:8080/api/tasks?page=0&size=10" -H "Authorization: Bearer <TOKEN>"
```

## 4) Endpoints
- `POST /api/auth/register` – body: `{email, password}`
- `POST /api/auth/login` – body: `{email, password}` → `{token}`
- `GET /api/tasks` – query: `page,size,status`
- `POST /api/tasks` – body: `{title, description, status}`
- `GET /api/tasks/{id}`
- `PATCH /api/tasks/{id}` – body: any of `title, description, status`
- `DELETE /api/tasks/{id}`

## 5) Notes
- Status accepted: `PENDING`, `IN_PROGRESS`, `COMPLETED`
- Passwords hashed with BCrypt
- Tokens expire after 7 days (configurable)

## 6) Postman
See `postman/Task API (Java).postman_collection.json`