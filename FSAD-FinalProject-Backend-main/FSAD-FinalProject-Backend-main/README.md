# Art Gallery Backend

A Spring Boot backend for the Art Gallery Platform with user authentication, artwork management, and image storage.

## Features

- User registration and login with JWT authentication
- Role-based access control (ARTIST, CURATOR, ADMIN)
- Artwork management with image upload
- H2 in-memory database
- RESTful API endpoints
- Simple web-based admin interface

## Technologies

- Spring Boot 3.2.0
- Spring Security
- JWT for authentication
- JPA/Hibernate
- H2 Database
- Maven

## Running the Application

1. Ensure you have Java 17+ and Maven installed.

2. Navigate to the backend directory:
   ```
   cd backend
   ```

3. Run the application:
   ```
   mvn spring-boot:run
   ```

4. The application will start on port 1234.

## Web Interface

### Admin Panel
- **URL**: http://localhost:1234/admin.html
- **Login Page**: http://localhost:1234/login.html
- Features:
  - View all users
  - View all artworks
  - Delete users and artworks
  - Direct link to H2 database console

### Database Console
- **URL**: http://localhost:1234/h2-console
  - JDBC URL: `jdbc:h2:mem:artgallerydb`
  - Username: `sa`
  - Password: `password`

## API Endpoints

### Authentication
- POST /auth/login - Login user
- POST /auth/register - Register new user
- POST /auth/signup - Alias for register

### Users
- GET /users - Get all users (Admin only)
- GET /users/{id} - Get user by ID
- PUT /users/{id} - Update user (Admin only)
- DELETE /users/{id} - Delete user (Admin only)

### Artworks
- GET /artworks - Get all artworks
- GET /artworks/{id} - Get artwork by ID
- POST /artworks - Create new artwork (Artist only, multipart/form-data)
- GET /artworks/{id}/image - Get artwork image
- DELETE /artworks/{id} - Delete artwork (Artist/Admin only)

### Health
- GET /health - Health check

## Database Schema

### Users Table
- id (Primary Key)
- name
- email (Unique)
- password (Encrypted)
- role (ARTIST, CURATOR, ADMIN)

### Artworks Table
- id (Primary Key)
- title
- description
- price
- image (BLOB)
- image_type
- artist_id (Foreign Key to Users)