# Smart Campus Events

A full-stack campus event management application built with a Java Spring Boot backend and an Angular frontend.

## Project Structure

- `backend/` - Spring Boot REST API, security, persistence, and WebSocket support.
- `frontend/` - Angular application for event browsing, authentication, admin event management, and bookings.

## Overview

This project provides a campus event management system with user registration/login, event listings, booking management, and admin controls. The frontend consumes backend APIs and uses JWT authentication to protect secured endpoints.

---

## Tech Stack

### Backend

- **Java 17**
  - Used as the runtime and language for the Spring Boot application.
- **Spring Boot 3.2.4**
  - Provides REST API infrastructure, auto-configuration, embedded server support, and dependency management.
- **Spring Web** (`spring-boot-starter-web`)
  - Used for REST controllers and HTTP endpoints.
- **Spring Data JPA** (`spring-boot-starter-data-jpa`)
  - Used for database access and repository pattern to persist entities like `User`, `Event`, and registrations.
- **Spring Security** (`spring-boot-starter-security`)
  - Used to protect API endpoints, configure authorization rules, and integrate JWT-based authentication.
- **JWT** (`jjwt-api`, `jjwt-impl`, `jjwt-jackson`)
  - Used for generating and validating JSON Web Tokens for stateless authentication.
- **WebSocket / STOMP** (`spring-boot-starter-websocket`)
  - Used to support real-time message delivery and event updates through WebSocket endpoints.
- **MySQL Connector/J** (`mysql-connector-j`)
  - Used as the runtime JDBC driver to connect Spring Boot with a MySQL database.
- **Validation** (`spring-boot-starter-validation`)
  - Used for request validation of incoming payloads.
- **Spring Boot Test** (`spring-boot-starter-test`)
  - Used for backend unit and integration tests.

### Frontend

- **Angular 21**
  - Used for building a modern Single Page Application (SPA) with routed views and reactive UI.
- **TypeScript**
  - Used as the frontend programming language.
- **Angular Router**
  - Used to define routes in `src/app/app.routes.ts` for dashboard, login, register, admin, and bookings.
- **Angular Forms**
  - Used for login/register forms and event management forms.
- **Angular Material / CDK**
  - Used for UI components and layout styling.
- **rxjs**
  - Used for HTTP request streams and reactive programming in services.
- **STOMP + SockJS** (`@stomp/stompjs`, `sockjs-client`)
  - Used for WebSocket communication from the Angular frontend to backend real-time endpoints.
- **QRCode** (`qrcode`)
  - Used for generating ticket QR codes in the UI.
- **Vitest**
  - Used for frontend testing.
- **Prettier**
  - Used for code formatting.

---

## How the Stack Is Used

### Backend Usage

- `backend/pom.xml`
  - Declares all backend dependencies including Spring Boot starters, JPA, Security, WebSocket, JWT, and MySQL.
- `backend/src/main/resources/application.properties`
  - Configures the database connection, JPA behavior, server port, and JWT properties.
  - Example: `spring.datasource.url=jdbc:mysql://localhost:3306/campus_events?createDatabaseIfNotExist=true`
- `backend/src/main/java/com/campus/CampusEventsApplication.java`
  - Main Spring Boot application entry point.
- `backend/src/main/java/com/campus/controller/` 
  - Contains REST controllers such as `AuthController`, `EventController`, and `RegistrationController`.
- `backend/src/main/java/com/campus/security/` 
  - Contains JWT utilities, request filters, CORS settings, security configuration, and WebSocket configuration.
- `backend/src/main/java/com/campus/repository/`
  - Uses Spring Data JPA repositories for data persistence.

### Frontend Usage

- `frontend/package.json`
  - Lists Angular, Material, STOMP, SockJS, QR code, and test tooling dependencies.
- `frontend/src/app/app.ts`
  - Bootstraps the root Angular component and imports the navigation outlet.
- `frontend/src/app/app.routes.ts`
  - Contains the route definitions for the SPA.
- `frontend/src/app/services/auth.service.ts`
  - Manages login, registration, token storage, and current user state.
- `frontend/src/app/services/auth.interceptor.ts`
  - Automatically attaches `Authorization: Bearer <token>` to outgoing API requests.
- `frontend/src/app/services/event.service.ts`
  - Handles API calls for events, event details, creation/update/deletion, booking, and booking history.

---

## Getting Started

### Backend setup

1. Open a terminal in `backend/`.
2. Build and run the Spring Boot app:
   ```bash
   mvn clean package
   mvn spring-boot:run
   ```
3. The backend listens on:
   - `http://localhost:8080`

### Frontend setup

1. Open a terminal in `frontend/`.
2. Install dependencies:
   ```bash
   npm install
   ```
3. Start the Angular dev server:
   ```bash
   npm start
   ```
4. The frontend runs on:
   - `http://localhost:4200`

### Database

- Uses MySQL. The connection is configured in `backend/src/main/resources/application.properties`.
- The application will automatically create the database if it does not exist.

---

## Available Functionality

- User registration and login with JWT authentication.
- Public event browsing.
- Admin event management routes.
- Booking registration for logged-in students.
- Real-time WebSocket support for event updates.
- Ticket generation with QR codes.

---

## Notes

- The frontend expects the backend to be available at `http://localhost:8080`.
- Security is stateless via JWT tokens, so the Angular app stores the token locally and sends it on protected requests.
- CORS is configured in `SecurityConfig` to permit requests from the Angular app.

---

## Useful Commands

- `npm start` — run frontend dev server
- `npm run build` — build frontend production assets
- `mvn spring-boot:run` — run backend
- `mvn test` — run backend tests

---

## Directory Summary

- `backend/` — Java + Spring Boot + MySQL + JWT + WebSocket
- `frontend/` — Angular + TypeScript + Material + STOMP + QR code

If you want, I can also add a quick API reference section describing the exact backend endpoints.```