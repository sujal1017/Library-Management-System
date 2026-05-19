# 📚 Library Management System

A Java-based console application that demonstrates the implementation of multiple Object-Oriented Design Patterns in a real-world Library Management System.

This project allows administrators, librarians, and students to manage library resources efficiently through book borrowing, returning, fine calculation, reporting, access control, notifications, and book state management.

---

# 🎯 Project Objectives

- Manage books and users efficiently
- Implement industry-standard Object-Oriented Design Patterns
- Demonstrate software engineering principles
- Provide a scalable and maintainable architecture
- Simulate real-world library operations

---

# 🚀 Features

## User Management

- Student Registration
- Librarian Management
- Admin Management
- User Authentication
- Role-Based Access

## Book Management

- Add Books
- Remove Books
- Search Books
- View Available Books
- Update Book Details

## Borrowing System

- Borrow Books
- Return Books
- Track Borrow Records
- Check Due Dates

## Fine Management

- Automatic Fine Calculation
- Overdue Tracking
- Fine Reports

## Notification System

- Borrow Notifications
- Return Notifications
- Overdue Notifications

## Report Generation

- Borrowed Books Report
- User Activity Report
- Fine Report
- Library Statistics

---

# 🏛 Design Patterns Implemented

## 1. Singleton Pattern

### Class

```java
singleton/Library.java
```

### Purpose

Ensures only one instance of the Library exists throughout the application.

### Benefits

- Centralized data management
- Global access point
- Memory efficient

---

## 2. Factory Pattern

### Class

```java
factory/UserFactory.java
```

### Purpose

Creates different types of users dynamically.

### Supported Users

- Student
- Librarian
- Admin

### Benefits

- Loose coupling
- Easy object creation
- Extensible architecture

---

## 3. Facade Pattern

### Class

```java
facade/LibraryFacade.java
```

### Purpose

Provides a simplified interface for complex library operations.

### Operations

- Borrow Book
- Return Book
- Search Book
- Generate Reports

### Benefits

- Simplifies client code
- Hides system complexity
- Improves maintainability

---

## 4. Proxy Pattern

### Classes

```java
proxy/LibraryAccess.java
proxy/LibraryProxy.java
```

### Purpose

Controls access to library resources.

### Features

- Permission Validation
- Security Layer
- Access Restriction

### Benefits

- Enhanced Security
- Controlled Resource Access

---

## 5. Observer Pattern

### Classes

```java
observer/Subject.java
observer/Observer.java
observer/NotificationService.java
```

### Purpose

Automatically notify users when important events occur.

### Events

- Book Borrowed
- Book Returned
- Book Overdue

### Benefits

- Event-driven communication
- Loose coupling
- Real-time notifications

---

## 6. State Pattern

### Classes

```java
state/BookState.java
state/AvailableState.java
state/IssuedState.java
state/OverdueState.java
state/ReturnedState.java
```

### Purpose

Represents different states of a book.

### Book State Flow

```text
Available
    ↓
Issued
    ↓
Overdue
    ↓
Returned
    ↓
Available
```

### Benefits

- Cleaner code
- Better state management
- Easy scalability

---

# 📂 Project Structure

```text
LibraryManagementSystem/
│
├── src/
│   │
│   ├── controller/
│   │   └── LibraryController.java
│   │
│   ├── facade/
│   │   └── LibraryFacade.java
│   │
│   ├── factory/
│   │   └── UserFactory.java
│   │
│   ├── model/
│   │   ├── Admin.java
│   │   ├── Book.java
│   │   ├── BorrowRecord.java
│   │   ├── Librarian.java
│   │   ├── Student.java
│   │   └── User.java
│   │
│   ├── observer/
│   │   ├── NotificationService.java
│   │   ├── Observer.java
│   │   └── Subject.java
│   │
│   ├── proxy/
│   │   ├── LibraryAccess.java
│   │   └── LibraryProxy.java
│   │
│   ├── service/
│   │   ├── FineService.java
│   │   └── ReportService.java
│   │
│   ├── singleton/
│   │   └── Library.java
│   │
│   ├── state/
│   │   ├── BookState.java
│   │   ├── AvailableState.java
│   │   ├── IssuedState.java
│   │   ├── OverdueState.java
│   │   └── ReturnedState.java
│   │
│   ├── view/
│   │   └── ConsoleView.java
│   │
│   └── Main.java
│
├── out/
│
└── README.md
```

---

# 📋 UML Overview

### Main Components

```text
User
│
├── Student
├── Librarian
└── Admin


Book
│
└── BookState
     ├── AvailableState
     ├── IssuedState
     ├── OverdueState
     └── ReturnedState


Observer
│
└── NotificationService


Library (Singleton)

LibraryFacade

LibraryProxy
```

---

# 🔄 Application Workflow

### Step 1

User logs into system.

### Step 2

System validates access using Proxy Pattern.

### Step 3

User performs operation through Facade.

### Step 4

Library Singleton updates records.

### Step 5

Book state changes according to operation.

### Step 6

Observer sends notifications.

### Step 7

Reports and fines are generated when required.

---

# 🛠 Technologies Used

| Technology | Purpose |
|------------|----------|
| Java | Core Programming Language |
| OOP Concepts | Software Design |
| Design Patterns | Architecture Implementation |
| Collections Framework | Data Storage |
| VS Code | Development Environment |

---

# ▶ How To Run

## Compile

```bash
javac -d out src/**/*.java
```

## Run

```bash
java -cp out Main
```

---

# 📊 Sample Functionalities

### Add Book

```text
Enter Book ID:
101

Enter Book Name:
Java Programming

Book Added Successfully
```

### Borrow Book

```text
Enter Student ID:
S101

Enter Book ID:
101

Book Issued Successfully
```

### Return Book

```text
Enter Book ID:
101

Book Returned Successfully
```

### Fine Calculation

```text
Book Overdue By: 5 Days

Fine: ₹50
```

---

# 🔮 Future Enhancements

- Database Integration (MySQL)
- GUI using JavaFX/Swing
- Online Library Portal
- Barcode Integration
- QR Code Support
- Email Notifications
- Cloud Deployment
- Mobile Application

---

# 📚 Learning Outcomes

This project demonstrates:

- Object-Oriented Programming
- Software Design Principles
- Design Pattern Implementation
- Application Architecture
- Code Reusability
- Maintainability
- Scalability

---

# 👨‍💻 Author

**Sujal Jartarghar**

Object-Oriented Modeling and Design (OOMD) Project

---

# 📜 License

This project is developed for academic and educational purposes only.

---

# ⭐ Acknowledgement

This project was developed as part of the Object-Oriented Modeling and Design (OOMD) course to demonstrate the practical implementation of Software Design Patterns in a Library Management System.
