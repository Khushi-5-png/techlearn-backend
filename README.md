# TechLearn – Backend API

Backend REST API for **TechLearn – Programming Learning and Quiz Management System**, built with **Java 21**, **Spring Boot**, and **PostgreSQL**.

## Tech Stack
- **Language:** Java 21
- **Framework:** Spring Boot (Web, Data JPA, Validation)
- **Database:** PostgreSQL
- **Build Tool:** Maven

## Project Structure
- `config` – CORS configuration, PBKDF2 password hashing, and default Admin initializer
- `controller` – REST API endpoints
- `dto` – Request and response DTOs with validation
- `entity` – JPA entities (`User`, `Role`, `Subject`, `Topic`, `Question`, `QuizAttempt`, `Bookmark`)
- `exception` – Custom exceptions and global JSON error handler
- `repository` – Spring Data JPA repositories
- `service` – Business logic (randomized quizzes, instant scoring, progress analytics)

## Implemented REST Endpoints

### Health & Auth
- `GET /api/health` – Server and database health check
- `POST /api/auth/register` – Register a new student
- `POST /api/auth/login` – Login for Student or Admin

### Subjects & Topics
- `GET /api/subjects` – List all subjects
- `GET /api/subjects/{id}` – Get subject details
- `POST /api/subjects` – Create a subject (Admin)
- `PUT /api/subjects/{id}` – Update a subject (Admin)
- `DELETE /api/subjects/{id}` – Delete a subject (Admin)
- `GET /api/subjects/{subjectId}/topics` – List ordered topics for a subject
- `GET /api/topics/{id}` – Read topic notes and code example
- `POST /api/subjects/{subjectId}/topics` – Add a topic (Admin)
- `PUT /api/topics/{id}` – Update a topic (Admin)
- `DELETE /api/topics/{id}` – Delete a topic (Admin)

### Quiz Questions & Submission
- `GET /api/subjects/{subjectId}/questions` – List all questions with answers (Admin)
- `GET /api/subjects/{subjectId}/quiz?limit=10` – Fetch randomized quiz questions (Student)
- `POST /api/subjects/{subjectId}/questions` – Add a question (Admin)
- `PUT /api/questions/{id}` – Update a question (Admin)
- `DELETE /api/questions/{id}` – Delete a question (Admin)
- `POST /api/quizzes/submit` – Submit quiz answers, calculate score, and return explanations

### Progress, History & Bookmarks
- `GET /api/students/{studentId}/history` – View student quiz history
- `GET /api/students/{studentId}/progress` – View overall and subject-wise progress
- `GET /api/admin/performance` – View all student quiz attempts (Admin)
- `GET /api/students/{studentId}/bookmarks` – List bookmarked questions
- `POST /api/students/{studentId}/bookmarks/{questionId}` – Bookmark a question
- `DELETE /api/students/{studentId}/bookmarks/{questionId}` – Remove a bookmark

## Local Setup
1. Create a PostgreSQL database named `techlearn_db`.
2. Update `src/main/resources/application.properties` with your PostgreSQL username and password.
3. Run `TechlearnBackendApplication` in IntelliJ IDEA (`http://localhost:8080`).