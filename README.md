# Student Manager API

A REST API built with Spring Boot for managing students. It supports full CRUD: create, read, update and delete.

## Tech stack

- Java 25
- Spring Boot
- Spring Data JPA
- H2 in-memory database
- Maven

## How the app is organised

A request goes to the controller, which passes it to the service. The service holds the logic and uses the repository to save or fetch data from the database.

## Endpoints

- POST /students : add a new student
- GET /students : list all students
- GET /students/{id} : find one student
- PUT /students/{id} : update a student
- DELETE /students/{id} : delete a student

## Example request

POST http://localhost:8080/students

{
  "name": "Kakarot",
  "email": "kakarot@example.com",
  "course": "Java"
}

## How to run

1. Install JDK 17 or newer.
2. Clone this repository.
3. Open it in VS Code and run StudentManagerApplication.java.
4. The app starts at http://localhost:8080.

## Planned features

- Validation and clean error messages
- MySQL database
- Login with Spring Security
- AI chatbot with a front end