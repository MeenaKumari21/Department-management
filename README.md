# Hibernate Assignment 3 – Department & Employee Management

## Project Overview

This project is a Java Hibernate application that demonstrates a **One-to-Many relationship** between `Department` and `Employee` without using Spring Data JPA.

A department can have multiple employees, while each employee belongs to one department.

---

## Technologies Used

- Java 21
- Hibernate ORM 6
- MySQL 8
- Maven
- Jakarta Persistence API

---

## Project Structure

```
src
└── main
    ├── java
    │   └── com.meena.department_management
    │       ├── dao
    │       ├── entity
    │       ├── util
    │       └── Main.java
    └── resources
        └── hibernate.cfg.xml
```

---

## Entity Relationship

```
Department (1)
      |
      | One-To-Many
      |
Employee (Many)
```

---

## Functional Requirements

- Create Department
- Add Employees to Department
- Retrieve Department by ID
- Retrieve All Departments
- Delete Department
- Transfer Employee (DAO Method)

---

## Hibernate Mapping

### Department

```java
@OneToMany(
    mappedBy = "department",
    cascade = CascadeType.ALL,
    fetch = FetchType.LAZY
)
```

### Employee

```java
@ManyToOne
@JoinColumn(name = "department_id")
private Department department;
```

---

## Features

- One-to-Many Mapping
- Cascade Operations
- Lazy Loading
- Hibernate Session Management
- Transaction Management
- MySQL Integration

---

## Submission Test Cases

| Test Case | Status |
|-----------|--------|
| Create Department | ✅ Passed |
| Add Employees | ✅ Passed |
| Transfer Employee | ✅ Implemented |
| Delete Department | ✅ Passed |
| Employee without Department | ✅ Supported |
| Cascade Operations | ✅ Passed |
| Department with No Employees | ✅ Passed |
| Fetch Type Validation | ✅ Passed |

---

## Database Tables

### Department

- id
- departmentName

### Employee

- id
- name
- salary
- department_id (Foreign Key)

---

## How to Run

### Clone Repository

```bash
git clone <repository-url>
```

### Navigate

```bash
cd department-employee-hibernate
```

### Compile

```bash
mvn clean compile
```

### Run

```bash
mvn exec:java
```

---

## Sample Menu

```
===== DEPARTMENT MANAGEMENT =====

1. Create Department
2. View Department By ID
3. View All Departments
4. Delete Department
5. Transfer Employee
6. Exit
```

---

## Learning Outcomes

- Hibernate Configuration
- One-to-Many Mapping
- Entity Relationships
- Cascade Operations
- Fetch Types (LAZY)
- Transaction Management
- CRUD Operations
- Hibernate SessionFactory

---

## Author

**Meena Kumari**

B.Tech – Artificial Intelligence and Data Science
