# Swimming School Management System

Desktop client-server application developed in Java for managing the work of a swimming school.

The application was developed as a graduation project at the Faculty of Organizational Sciences, University of Belgrade. The system supports instructor login, student management, course records, certificates, and report generation.

---

## Features

- Desktop client-server architecture
- Multi-user support using threads
- Socket-based communication
- CRUD operations
- Report generation with JasperReports
- Unit testing with JUnit

---

## Project Structure

The system is organized into three NetBeans projects:

- `SEMINARSKI_Klijent` – client-side desktop application with Java Swing forms
- `SEMINARSKI_Server` – server-side application responsible for request processing, business logic, and database communication
- `SEMINARSKI_Zajednicki` – shared module containing domain classes, transfer objects, and common logic used by both client and server

---

## Technologies

- Java 23
- Java Swing
- MySQL
- JDBC
- Socket Programming
- Multithreading
- JasperReports
- JUnit
- NetBeans IDE
- SQLyog

---

## Main Functionalities

### Instructor

- Instructor login

### Student Management

- Create student
- Search students
- Update student data
- Delete student

### Course Record Management

- Create course record
- Search course records
- Update course record

### Certificate Management

- Add certificate information

---

## Domain Model

The main domain classes used in the system are:

- `Ucenik`
- `Instruktor`
- `NivoPlivanja`
- `PlanTreninga`
- `EvidencijaKursa`
- `StavkaEvidencijeKursa`
- `Sertifikat`
- `InSe` – associative class between instructors and certificates

These classes are also represented in the relational database model.

---

## Architecture

The application follows a client-server architecture. Communication between the client and server is implemented using sockets.

The server processes client requests, executes system operations, communicates with the MySQL database through JDBC, and returns responses to the client application.

The client application provides a graphical user interface implemented with Java Swing.

---

## Software Design Concepts

- Object-Oriented Programming
- Client-Server Architecture
- Socket Communication
- Multithreading
- MVC Pattern
- Generic Repository Pattern
- System Operations Pattern
- Relational Database Design
- Report Generation

---

## Reports

The application uses JasperReports for generating reports related to swimming school course records.

---

## Testing

JUnit was used for testing selected server-side functionalities and business logic operations within the application.

---

## Author

Boris Ičagić
