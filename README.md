# Experiment 7 Backend — Spring Boot RBAC (JWT)

## Tech

- Spring Boot `3.2.5`
- Spring Security + OAuth2 Resource Server (JWT)
- Spring Data JPA
- H2 in-memory DB (demo)

## Run

### Windows PowerShell

```powershell
.\mvnw.cmd spring-boot:run
```

### macOS/Linux

```bash
./mvnw spring-boot:run
```

Server: `http://localhost:8080`

## Demo users (seeded automatically)

The app seeds two users at startup (see `config/DataInitializer.java`):

| Username | Password | Role |
|---------:|----------|------|
| user1 | user123 | ROLE_USER |
| admin1 | admin123 | ROLE_ADMIN |

## Endpoints

### Public

- `GET /api/public/hello`
  - No auth required

### Login

- `POST /api/auth/login`
  - Body:
    ```json
    {"username":"user1","password":"user123"}
    ```
  - Response (example):
    ```json
    {"tokenType":"Bearer","accessToken":"<JWT>","expiresInSeconds":3600}
    ```

### User-protected

- `GET /api/user/profile`
  - Requires `ROLE_USER` or `ROLE_ADMIN`

### Admin-protected

- `GET /api/admin/dashboard`
  - Requires `ROLE_ADMIN`

## 401 vs 403

- **401 Unauthorized**: request has no token (or invalid token)
  - Example: call `GET /api/user/profile` without `Authorization: Bearer <token>`
- **403 Forbidden**: request has a valid token, but role is not allowed
  - Example: login as `user1`, then call `GET /api/admin/dashboard`

## H2 Console (optional)

- URL: `http://localhost:8080/h2-console`
- JDBC URL: `jdbc:h2:mem:exp7db`
- Username: `sa`
- Password: *(blank)*

## Tests

```powershell
.\mvnw.cmd -q clean test
```

The tests validate:
- Public endpoint is accessible
- `/api/user/**` returns 401 without token
- `ROLE_USER` can access `/api/user/**` but gets 403 on `/api/admin/**`
- `ROLE_ADMIN` can access `/api/admin/**`
