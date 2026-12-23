# ✅ Todo App

A simple Todo application built with Spring Boot and H2 Database.

## Tech Used
- Java + Spring Boot
- Spring Data JPA
- H2 In-Memory Database
- Maven

## How to Run
1. Clone this repo
2. Open in VS Code / IntelliJ
3. Run `TodoApplication.java`
4. App runs on `http://localhost:8080`

## API Endpoints
- GET `/api/tasks` - Get all tasks
- POST `/api/tasks` - Create a new task

Example to create a task:
```json
{
  "title": "Buy groceries",
  "description": "Milk and eggs",
  "status": "PENDING"
}
