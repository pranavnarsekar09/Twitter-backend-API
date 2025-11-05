## Spring Boot Social Media API – Starter Project

Minimal starter with Web, Security (JWT-ready), JPA (MySQL), Validation, Lombok.

### Tech
- Spring Boot Web, Security, Data JPA, Validation
- MySQL Connector/J
- JJWT (0.11.5)
- Lombok

### Getting Started
1. Java 17+
2. Configure `src/main/resources/application.properties` with your MySQL creds.
3. Build and run:
```bash
mvn spring-boot:run
```

### API
- POST `/api/auth/register` { username, email, password }
- POST `/api/auth/login` { username, password } → { token, username }
- POST `/api/posts?username=alice` { content } → creates a post (starter uses query param for user)
- GET `/api/posts` → list posts

Note: Security is configured stateless and open by default for a smoother start. JWT generation is provided; wiring a JWT filter and secured endpoints can be added next.

### Project Structure
- `entity/` JPA entities: `User`, `Post`, `Comment`, `PostLike`
- `repository/` Spring Data repositories
- `service/` `AuthService`, `PostService`, `JwtService`
- `controller/` `AuthController`, `PostController`
- `config/` `SecurityConfig`, `BeansConfig`


