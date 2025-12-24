Investment Banking Deal Pipeline Management Portal
Overview

This is a full-stack web application to help investment banks manage their deal pipeline, including mergers & acquisitions, equity financing, debt offerings, and IPO mandates. The portal tracks deal prospects, monitors progress, and provides secure access for different user roles.

Frontend: Angular 18
Backend: Spring Boot (REST API)
Database: MongoDB
Authentication: JWT-based
Deployment: Docker

Features:
User authentication and authorization using JWT
Role-based access control (Admin and User roles)
CRUD operations for deals
Dashboard to view deal pipeline
Dockerized for easy deployment

Technologies Used:
Frontend: Angular 18, HTML, CSS, TypeScript
Backend: Spring Boot, Java, Spring Security, JWT
Database: MongoDB
Deployment: Docker and Docker Compose
Testing: Karma and Jasmine for Angular, JUnit for Spring Boot

Frontend Structure:
Components: Angular components for pages and UI
Services: API calls and business logic
Guards: Protect routes based on user role
Directives: Custom DOM behavior

Backend Structure:
Controllers: Handle REST API requests
Services: Business logic
Repositories: MongoDB data access
Models: Entity classes
Security: JWT and Spring Security configuration

Frontend Setup:

Navigate to frontend folder: cd PipeFront
Install dependencies: npm install
Run frontend: ng serve
Access at http://localhost:4200

Backend Setup

Navigate to backend folder: cd Bank_Backend
Build project: mvn clean install
Run backend: java -jar target/bank_backend-0.0.1-SNAPSHOT.jar
Access backend at http://localhost:9999

Docker Deployment:
Build Docker images
Run containers

Authentication:
Login via frontend using registered credentials
JWT token is stored in localStorage
Angular HttpInterceptor automatically adds token to requests
Protected routes are enforced using Angular Route Guards

Testing:
Frontend: ng test
Backend: mvn test
