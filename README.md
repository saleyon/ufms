# University Facility Management System (UFMS)

A Java-based, menu-driven application designed to manage university facilities and reservations using Object-Oriented Programming (OOP) principles.

The system allows students and lecturers to reserve university facilities, check availability, manage reservations, and access facility information without any financial transactions.

---

## 📌 Table of Contents

- [Project Overview](#project-overview)
- [Objectives](#objectives)
- [Features](#features)
- [Supported Facilities](#supported-facilities)
- [User Roles](#user-roles)
- [OOP Concepts](#oop-concepts)
- [System Architecture](#system-architecture)
- [Project Structure](#project-structure)
- [Booking Rules](#booking-rules)
- [Exception Handling](#exception-handling)
- [Technologies Used](#technologies-used)
- [Installation and Execution](#installation-and-execution)
- [Sample Workflow](#sample-workflow)
- [Future Improvements](#future-improvements)
- [Academic Purpose](#academic-purpose)
- [Contributors](#contributors)

---

## 1. Project Overview

University Facility Management System (UFMS) is a console-based Java application developed to simplify the management and reservation of university facilities.

Traditional facility management methods may result in scheduling conflicts, inefficient resource allocation, and difficulties tracking facility availability.

This system provides a centralized mechanism for managing facilities and reservations while demonstrating fundamental and advanced Object-Oriented Programming concepts.

**All university facilities are free of charge for authorized students and lecturers.**

---

## 2. Objectives

### General Objective

To develop a Java-based University Facility Management System using Object-Oriented Programming principles.

### Specific Objectives

- Manage different types of university facilities.
- Register students and lecturers.
- Check facility availability.
- Create and manage reservations.
- Prevent invalid facility bookings.
- Validate booking duration and facility capacity.
- Cancel existing reservations.
- Demonstrate inheritance, encapsulation, abstraction, and polymorphism.
- Implement interfaces and custom exception handling.
- Provide an interactive, menu-driven console application.

---

## 3. Features

- Facility registration and management
- Student and lecturer management
- Facility availability checking
- Facility reservation
- Reservation cancellation
- Booking duration validation
- Facility capacity validation
- Custom exception handling
- Interactive console menu
- Object-oriented system design

---

## 4. Supported Facilities

| Facility | Purpose | Proposed Maximum Capacity |
|---|---|---:|
| Classroom | Lectures and academic sessions | 100 |
| Laboratory | Practical and experimental activities | 50 |
| Auditorium | Conferences and large events | 1,000 |
| Meeting Hall | Meetings and group discussions | 200 |
| Library | Reading and academic research | 500 |

> The capacities are illustrative values defined for this academic project, not official university regulations.

---

## 5. User Roles

### Student

- Access facility information.
- Check facility availability.
- Reserve available facilities.
- Cancel reservations.
- View reservation information.

### Lecturer

- Access facility information.
- Reserve classrooms and other university facilities.
- Reserve facilities for academic activities.
- Manage reservations.

Both user categories can access facilities without payment.

---

## 6. OOP Concepts

### 6.1 Encapsulation

Encapsulation protects object data by restricting direct access to fields and providing controlled access through methods.

Examples:

- Private facility attributes
- Private user attributes
- Getter and setter methods
- Controlled reservation status updates

### 6.2 Inheritance

Inheritance allows subclasses to reuse attributes and methods from their parent classes.

```text
Facility
├── Classroom
├── Laboratory
├── Auditorium
├── MeetingHall
└── Library

User
├── Student
└── Lecturer
```

### 6.3 Abstraction

Abstract classes define common characteristics and behaviors without requiring every implementation detail to be specified in the parent class.

Abstract classes:

- `Facility`
- `User`

### 6.4 Polymorphism

Polymorphism allows objects of different subclasses to be accessed through a common superclass reference.

Example:

```java
Facility facility = new Classroom(...);
facility.displayDetails();
```

Different facility subclasses can provide their own implementations of inherited methods.

### 6.5 Interface

The `BookingRules` interface defines common booking requirements and validation operations.

It demonstrates:

- Interface implementation
- Interface constants
- Method contracts
- Standardized booking validation

### 6.6 Exception Handling

Custom exceptions handle invalid operations and unexpected booking conditions without abruptly terminating the application.

### 6.7 Association

The `Reservation` class establishes a relationship between a `User` and a `Facility`.

---

## 7. System Architecture

```text
             UniversityFacilityTest
                       |
                       v
               FacilityService
                       |
          +------------+------------+
          |            |            |
          v            v            v
       Facility       User      Reservation
          |            |
          |            |
    +-----+-----+    +-+----------+
    |           |    |            |
    v           v    v            v
 Classroom   Library Student   Lecturer
 Laboratory
 Auditorium
 MeetingHall
```

### Main Components

| Component | Responsibility |
|---|---|
| `Facility` | Defines common facility attributes and behaviors |
| `User` | Defines common user attributes and behaviors |
| `BookingRules` | Defines booking validation requirements |
| `Reservation` | Represents a facility reservation |
| `FacilityService` | Manages facilities, users, and reservations |
| `UniversityFacilityTest` | Runs the application and handles user interaction |

---

## 8. Project Structure

```text
University-Facility-Management-System/
│
├── README.md
│
├── BookingRules.java
├── Facility.java
├── User.java
│
├── Classroom.java
├── Laboratory.java
├── Auditorium.java
├── MeetingHall.java
├── Library.java
│
├── Student.java
├── Lecturer.java
│
├── Reservation.java
├── FacilityService.java
│
├── FacilityNotFoundException.java
├── FacilityUnavailableException.java
├── InvalidBookingException.java
│
└── UniversityFacilityTest.java
```

### File Descriptions

| File | Description |
|---|---|
| `BookingRules.java` | Interface defining booking rules and constants |
| `Facility.java` | Abstract superclass for all facilities |
| `User.java` | Abstract superclass for system users |
| `Classroom.java` | Classroom implementation |
| `Laboratory.java` | Laboratory implementation |
| `Auditorium.java` | Auditorium implementation |
| `MeetingHall.java` | Meeting hall implementation |
| `Library.java` | Library implementation |
| `Student.java` | Student user implementation |
| `Lecturer.java` | Lecturer user implementation |
| `Reservation.java` | Represents a facility booking |
| `FacilityService.java` | Handles system management operations |
| `FacilityNotFoundException.java` | Handles nonexistent facilities |
| `FacilityUnavailableException.java` | Handles unavailable facilities |
| `InvalidBookingException.java` | Handles invalid booking requests |
| `UniversityFacilityTest.java` | Main application and interactive menu |

---

## 9. Booking Rules

The system uses predefined booking validation rules.

| Rule | Proposed Value |
|---|---|
| Minimum booking duration | 1 hour |
| Maximum booking duration | 8 hours |
| Minimum attendees | 1 |
| Maximum attendees | Facility-specific capacity |
| Facility availability | Must be available |
| Booking cost | Free |

### Booking Validation

A reservation is accepted only when:

1. The requested facility exists.
2. The facility is available.
3. The booking duration is valid.
4. The number of attendees is within the facility capacity.
5. The requesting user is valid.

The booking duration and capacity values are configurable academic assumptions.

---

## 10. Exception Handling

The system implements custom exceptions to improve reliability.

| Exception | Description |
|---|---|
| `FacilityNotFoundException` | Thrown when the requested facility does not exist |
| `FacilityUnavailableException` | Thrown when a facility is unavailable for booking |
| `InvalidBookingException` | Thrown when booking requirements are violated |

Example:

```java
try {
    // Perform reservation operation
} catch (FacilityUnavailableException e) {
    System.out.println(e.getMessage());
}
```

---

## 11. Technologies Used

- **Programming Language:** Java
- **Programming Paradigm:** Object-Oriented Programming
- **Application Type:** Console-based application
- **Data Storage:** In-memory Java collections
- **Development Environment:** IntelliJ IDEA, Eclipse, NetBeans, or VS Code
- **Version Control:** Git (optional)

---

## 12. Installation and Execution

### Prerequisites

- Java Development Kit (JDK 17 or later recommended)
- Terminal or Command Prompt
- Java-compatible IDE (optional)

### Step 1: Verify Java Installation

```bash
java -version
javac -version
```

### Step 2: Clone the Repository

```bash
git clone <repository-url>
```

### Step 3: Navigate to the Project Directory

```bash
cd University-Facility-Management-System
```

### Step 4: Compile the Java Files

```bash
javac *.java
```

### Step 5: Run the Application

```bash
java UniversityFacilityTest
```

---

## 13. Sample Workflow

```text
Start Application
       |
       v
Display Main Menu
       |
       v
Select Operation
       |
       v
Select User and Facility
       |
       v
Validate Booking Request
       |
       +--------------------+
       |                    |
       v                    v
    Valid                Invalid
       |                    |
       v                    v
Create Reservation    Display Error
       |                    |
       +----------+---------+
                  |
                  v
           Return to Menu
```

### Example Reservation

```text
User Type: Student
Facility: Laboratory
Booking Duration: 3 hours
Number of Attendees: 25

Booking validation successful.
Reservation created successfully.

Booking Cost: Free
```

*The exact menu and output depend on the implementation.*

---

## 14. Future Improvements

- Graphical User Interface (GUI)
- Database integration using MySQL or PostgreSQL
- User authentication and authorization
- Administrator dashboard
- Date and time-based scheduling
- Reservation conflict detection
- Email notifications
- Web-based reservation platform
- Reservation history
- Facility maintenance scheduling
- Persistent data storage
- Role-based access control

---

## 15. Academic Purpose

This project was developed as part of an undergraduate Object-Oriented Programming course.

It demonstrates the practical application of Java programming concepts to a real-world university resource management problem.

### Concepts Demonstrated

- Classes and Objects
- Encapsulation
- Inheritance
- Polymorphism
- Abstraction
- Interfaces
- Constants
- Exception Handling
- Java Collections
- Object Relationships
- Menu-Driven Programming

---

## 16. Contributors

| No. | Full Name | Role |
|---:|---|---|
| 1 | Member 1 | Team Leader |
| 2 | Member 2 | Developer |
| 3 | Member 3 | Developer |
| 4 | Member 4 | Developer |
| 5 | Member 5 | Developer |
| 6 | Member 6 | Developer |

---

## 17. License

This project is intended for educational and academic purposes.

---

**University Facility Management System (UFMS)**

*Developed using Java and Object-Oriented Programming principles.*
