# Task Master

A powerful task management API built with Spring Boot 3, designed for teams to collaborate efficiently.

## Tech Stack

- **Framework**: Spring Boot 3.2.0 (Java 17)
- **Security**: Spring Security + JWT (jjwt 0.12.6)
- **Database**: PostgreSQL
- **ORM**: Spring Data JPA
- **Build Tool**: Maven

## Features

### User Authentication
- Secure registration and login with JWT tokens
- BCrypt password hashing
- Protected endpoints with token-based auth

### Task Management
- Create, read, update, delete tasks
- Filter by status, priority, assignee
- Search by title and description
- Sort and paginate results
- Status workflow: OPEN → IN_PROGRESS → COMPLETED

### Team Collaboration
- Create and manage teams
- Add/remove team members with roles (OWNER, MEMBER)
- Assign tasks to team members

### Comments & Attachments
- Add comments to tasks
- Upload file attachments to tasks
- View comment and attachment history

## API Endpoints

### Authentication
| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | `/api/auth/register` | Register new user |
| POST | `/api/auth/login` | Login and get JWT |

### User
| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/api/users/me` | Get current user profile |
| PUT | `/api/users/me` | Update profile |

### Tasks
| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | `/api/tasks` | Create task |
| GET | `/api/tasks` | List tasks (with filters) |
| GET | `/api/tasks/{id}` | Get task by ID |
| PUT | `/api/tasks/{id}` | Update task |
| PATCH | `/api/tasks/{id}/status` | Update task status |
| DELETE | `/api/tasks/{id}` | Delete task |

### Task Comments & Attachments
| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | `/api/tasks/{id}/comments` | Add comment |
| GET | `/api/tasks/{id}/comments` | List comments |
| POST | `/api/tasks/{id}/attachments` | Upload attachment |
| GET | `/api/tasks/{id}/attachments` | List attachments |

### Teams
| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | `/api/teams` | Create team |
| GET | `/api/teams` | List user's teams |
| POST | `/api/teams/{id}/members` | Add member |
| DELETE | `/api/teams/{id}/members/{userId}` | Remove member |

## Quick Start

### Prerequisites
- Java 17+
- PostgreSQL
- Maven

### Configuration

Configure your database in `src/main/resources/application.yml`:

```yaml
spring:
  datasource:
    url: jdbc:postgresql://localhost:5432/taskmaster
    username: your_username
    password: your_password
  jpa:
    hibernate:
      ddl-auto: update

app:
  jwt:
    secret: your-256-bit-secret-key-here
    expiration: 86400000
```

### Run

```bash
./mvnw spring-boot:run
```

The API will be available at `http://localhost:8080`

## Project Structure

```
src/main/java/com/projects/taskmaster/
├── config/           # Configuration classes
├── controller/      # REST controllers
├── dto/             # Data Transfer Objects
├── entity/          # JPA entities
├── repository/      # Data repositories
├── security/        # Security & JWT components
├── service/         # Business logic
└── exception/       # Exception handling
```

## License

MIT
