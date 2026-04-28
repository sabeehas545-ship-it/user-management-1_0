# User Management System

## Overview
A full-stack user management application consisting of a Spring Boot backend API and an Angular frontend. The system provides CRUD operations for managing user records with name, email, and notes.

## Architecture

### Backend (Spring Boot)
- **Framework**: Spring Boot 3.x
- **Database**: H2 In-Memory Database
- **ORM**: JPA/Hibernate
- **Security**: Spring Security (disabled for development)
- **API**: RESTful endpoints
- **Port**: 8080

#### Key Components:
- **UserController**: REST API endpoints (`/api/users`)
- **UserService**: Business logic layer
- **UserRepository**: Data access layer
- **User Entity**: JPA entity with id, name, email, note fields
- **CORS Configuration**: Allows requests from Angular frontend
- **Security Configuration**: Permits H2 console and API access

#### API Endpoints:
- `GET /api/users` - Get all users
- `GET /api/users/{id}` - Get user by ID
- `POST /api/users` - Create new user
- `PUT /api/users/{id}` - Update user
- `DELETE /api/users/{id}` - Delete user

### Frontend (Angular)
- **Framework**: Angular (latest version)
- **Port**: 4200
- **Communication**: HTTP client calls to backend API

## Setup Instructions

### Prerequisites
- Java 17 or higher
- Node.js 18+ and npm
- Maven (or use included mvnw wrapper)

### Backend Setup
1. Navigate to project root:
   ```bash
   cd user-management-1_0
   ```

2. Start the Spring Boot application:
   ```bash
   ./mvnw spring-boot:run
   ```

3. Verify backend is running:
   - API: http://localhost:8080/api/users
   - H2 Console: http://localhost:8080/h2-console

### Frontend Setup
1. Navigate to Angular project directory (assuming separate project):
   ```bash
   cd path/to/angular-project
   ```

2. Install dependencies:
   ```bash
   npm install
   ```

3. Start Angular development server:
   ```bash
   ng serve
   ```

4. Access application at: http://localhost:4200

## Database Configuration

### H2 Database
- **URL**: jdbc:h2:mem:testdb
- **Username**: sa
- **Password**: (empty)
- **Type**: In-memory (data persists only during runtime)

### H2 Console Access
1. Start the application
2. Navigate to: http://localhost:8080/h2-console
3. Use credentials above
4. Click "Connect"

## Trade-offs and Design Decisions

### Database Choice (H2 In-Memory)
**Pros:**
- Zero configuration setup
- Fast startup time
- No external database dependency
- Perfect for development/demo

**Cons:**
- Data is lost when application restarts
- Not suitable for production
- Limited concurrent access
- No persistence across deployments

**Recommendation**: Replace with PostgreSQL/MySQL for production

### Security Configuration
**Current Setup (Development):**
- All endpoints publicly accessible
- CSRF disabled
- No authentication required

**Trade-offs:**
- **Pros**: Easy development, quick testing
- **Cons**: No security in development environment
- **Production**: Implement proper authentication (JWT/OAuth2)

### CORS Configuration
**Current Setup:**
- Allows requests from http://localhost:4200 only
- Permits all HTTP methods and headers

**Trade-offs:**
- **Pros**: Secure, prevents unauthorized cross-origin requests
- **Cons**: Must specify allowed origins explicitly
- **Alternative**: Could use global CORS config for more flexibility

### Architecture Patterns
**Service Layer Pattern:**
- Separates business logic from controllers
- Improves testability and maintainability
- Slight overhead for simple CRUD operations

**Trade-off**: For this simple application, direct repository access in controllers could work, but service layer provides better structure for future enhancements.

### Validation
**Current**: Basic Jakarta validation on request DTOs

**Trade-off**: No custom validation rules implemented yet. Could add email format validation, uniqueness constraints, etc.

### Error Handling
**Current**: Basic Spring Boot error handling

**Trade-off**: No custom exception handling or user-friendly error messages. Could implement GlobalExceptionHandler for better error responses.

## Development Notes

### Running Both Services
1. Start backend: `./mvnw spring-boot:run`
2. Start frontend: `ng serve` (in separate terminal)
3. Access frontend at http://localhost:4200

### Testing API
Use tools like Postman or curl:
```bash
# Get all users
curl http://localhost:8080/api/users

# Create user
curl -X POST http://localhost:8080/api/users \
  -H "Content-Type: application/json" \
  -d '{"name":"John Doe","email":"john@example.com","note":"Test user"}'
```

### Common Issues
1. **CORS Errors**: Ensure Angular is running on port 4200
2. **Connection Refused**: Ensure backend is started and running
3. **H2 Console Access Denied**: Check SecurityConfig permits /h2-console/**
4. **Database Issues**: H2 data is lost on restart - expected behavior

## Future Enhancements
- Add authentication/authorization
- Implement proper database (PostgreSQL/MySQL)
- Add comprehensive validation
- Implement proper error handling
- Add unit and integration tests
- Add API documentation (Swagger/OpenAPI)
- Implement pagination for large datasets
- Add logging and monitoring
