# 🎬 Secure Movie Library API

## 🧩 Description
A secure **Spring Boot REST API** for managing movies.  
Users can register, login, and view movies. Admins can **create, update, and delete** movies. All operations are protected using **JWT authentication**, and passwords are securely hashed with **BCrypt**.

Each movie stored includes:  
`id`, `title`, `director`, `year`, `genre`, `user_id` (owner).

---

## ⚙️ Features
- **POST /auth/register** → Register a new user/admin (**200 OK**)
- **POST /auth/login** → Login and receive JWT token (**200 OK**)

- **POST /movies** → Create a new movie (**ADMIN only**) (**200 OK**)
- **GET /movies** → Retrieve all movies (**USER & ADMIN**) (**200 OK**)
- **GET /movies/{id}** → Retrieve a single movie by ID (**USER & ADMIN**) (**200 OK**)
- **PUT /movies/{id}** → Update a movie (**ADMIN only**) (**200 OK**)
- **DELETE /movies/{id}** → Delete a movie (**ADMIN only**) (**200 OK**)

---

## 💡 Concepts Used
- **Spring Boot** for building RESTful backend services
- **JWT (JSON Web Tokens)** for authentication & authorization
- **BCrypt** for password hashing
- **Spring Data JPA** for ORM and database persistence
- **DTO Mapping** → JSON → DTO → Entity
- **Custom Exceptions** (`RuntimeException` used for simplicity)
- **Global Exception Handling** for clean API error responses
- **Security Layer** → `JwtAuthenticationFilter` validates JWT and sets Spring Security context
- **Clean Layered Architecture**  
  `Controller → Service → Repository → Entity → DTO → Security → Exception`

---

## 🔁 User & Movie Flow
1. **User/Admin Registration**
    - POST `/auth/register` with username, email, password, and role (`USER` or `ADMIN`)
    - Password is hashed and user saved

2. **User/Admin Login**
    - POST `/auth/login` with email and password
    - If valid, receive a JWT token

3. **Access Movie Routes**
    - Send JWT in the `Authorization` header:
      ```
      Authorization: Bearer <your_jwt_token>
      ```
    - Only authenticated users can access `/movies` routes
    - **ADMIN** → Full CRUD
    - **USER** → Can only view movies

---

## 🧠 Learning Focus
- JWT-based **stateless authentication**
- Role-based **authorization**
- Password security with **BCrypt**
- RESTful CRUD operations for a protected resource
- Mapping between **DTOs and entities**
- Exception handling for clean API responses

---

## 🧑‍💻 Developed By
**Name:** Sajid Hussain  
**Project:** Secure Movie Library API  
**Language:** ☕ Java  
**Date:** 26 November 2025
