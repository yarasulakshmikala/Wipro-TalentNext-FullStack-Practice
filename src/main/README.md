
# Student Management REST API

## Project Overview
This project is developed using Spring Boot to manage
student information through REST APIs.

## Technologies Used
- Java 21
- Spring Boot
- Spring Web
- Maven
- Postman

## Student Details
- Student ID
- Student Name
- Department
- Email
- Marks

## REST API Endpoints

| Method | Endpoint | Description |
|---|---|---|
| GET | /students | Get all students |
| GET | /students/{id} | Get student by ID |
| POST | /students | Add student |
| PUT | /students/{id} | Update student |
| DELETE | /students/{id} | Delete student |

## Features
- Create student records
- Retrieve student details
- Update student information
- Delete student records
- Test APIs using Postman

## How to Run

1. Clone the repository.
2. Open the project in VS Code.
3. Run the application using:

   mvnw.cmd spring-boot:run

4. Open http://localhost:8080/students

## Storage
Student records are temporarily stored in an
in-memory ArrayList. MySQL integration will be
implemented in Phase 2.

## Project Status
Phase 1 - Spring Boot REST API Fundamentals Completed.
