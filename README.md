> Originally built by [Vijayendra Kumar Dasari](https://github.com/mikey3110). Copied here with the author's permission.

# Task Management System — REST API

A secure REST API for managing tasks, built with Spring Boot. Users register and log in to get a JWT, then use that token to create, list, update and delete tasks.

**Stack:** Java 17 · Spring Boot 3 · Spring Security · JWT (jjwt) · BCrypt · Spring Data JPA · MySQL · Bean Validation · Swagger (OpenAPI)

---

## Features

- **Register and log in.** Passwords are hashed with **BCrypt** before they are stored.
- **JWT authentication.** Login returns a signed token (HS256, valid for 1 hour). A custom `JwtAuthenticationFilter` checks it on every protected request.
- **Stateless security.** `SecurityConfig` leaves `/api/auth/**` and Swagger public and requires a valid token for everything else.
- **Task CRUD** with a status workflow: `PENDING` → `IN_PROGRESS` → `COMPLETED`.
- **Input validation.** Request DTOs use `@Valid` with Bean Validation constraints.
- **Audit and concurrency fields.** Tasks record `createdAt` / `updatedAt` and carry a `@Version` field for optimistic locking.
- **Interactive docs** through Swagger UI.

## Project structure

```
src/main/java/com/TMS/
├── controller/   AuthController, TaskController
├── service/      AuthService, TaskService (+ impl/)
├── repository/   UserRepository, TaskRepository
├── entity/       User, Task, Role, TaskStatus
├── dto/          RegisterRequest, LoginRequest, TaskRequest, AuthResponse
├── security/     JwtService, JwtAuthenticationFilter
└── config/       SecurityConfig, ApplicationConfig, AuthenticationConfig, OpenApiConfig
```

## Run it locally

**Prerequisites:** Java 17+, MySQL 8

1. Create the database:
   ```sql
   CREATE DATABASE task_management;
   ```
2. Set environment variables. `JWT_SECRET` must be at least 32 characters.
   ```bash
   export DB_USERNAME=root
   export DB_PASSWORD=your_mysql_password
   export JWT_SECRET=$(openssl rand -hex 32)
   ```
   On Windows PowerShell use `$env:DB_PASSWORD = "..."` and so on.
3. Start the app:
   ```bash
   ./mvnw spring-boot:run
   ```

The API runs on `http://localhost:8080`. Swagger UI is at **http://localhost:8080/swagger-ui/index.html**.

## Endpoints

| Method | Path | Auth | Description |
|---|---|---|---|
| POST | `/api/auth/register` | public | Create an account, returns a JWT |
| POST | `/api/auth/login` | public | Log in, returns a JWT |
| POST | `/api/tasks` | Bearer token | Create a task |
| GET | `/api/tasks` | Bearer token | List tasks |
| PUT | `/api/tasks/{id}` | Bearer token | Update a task |
| DELETE | `/api/tasks/{id}` | Bearer token | Delete a task |

### Example

```bash
# 1. Log in and copy the token from the response
curl -X POST http://localhost:8080/api/auth/login \
  -H "Content-Type: application/json" \
  -d '{"email":"you@example.com","password":"secret123"}'

# 2. Create a task with the token
curl -X POST http://localhost:8080/api/tasks \
  -H "Authorization: Bearer <token>" \
  -H "Content-Type: application/json" \
  -d '{"title":"Write README","description":"Document the API","status":"PENDING"}'
```

## Planned improvements

- Scope tasks to the logged-in user, so each user sees only their own tasks
- Return `404` with a proper error body when a task is not found
- Add integration tests with Testcontainers

## Author

**Vijayendra Kumar Dasari** · [GitHub](https://github.com/mikey3110) · [LinkedIn](https://www.linkedin.com/in/vijayendra-kumar-dasari-530b71415/) · [Portfolio](https://mikey3110.github.io)
