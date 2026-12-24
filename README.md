# Code SMS — Student Management System

A Java-based Student Management System built using **Java, JDBC, and MySQL**. This project provides a console-based interface for managing student records, class-section information, and student reports.

> **Current Version:** v0.05  
> **Status:** Under Development

## Features

### Student Management
- Add student records.
- View individual student details using Student ID.
- Update student information.
- Delete student records.

### Class & Section Management
- Add class and section combinations.
- Edit class-section information.
- Remove class-section records.

### Student Reports
- View students class-wise.
- View students class-section-wise.
- Display total student count.
- Handle empty search results.

### Application
- Login system.
- Interactive dashboard.
- Repeat operations without restarting the application.
- JDBC resource management using try-with-resources.

## Tech Stack

| Technology | Purpose |
|---|---|
| Java | Application development |
| JDBC | Database connectivity |
| MySQL | Relational database |
| VS Code | Development environment |

## Repository Structure

```text
Code-SMS-Student-Management-System/
│
├── .vscode/    # VS Code configuration
├── dbms/       # Database-related files
├── out/        # Compiled output
├── src/        # Java source code
├── run.bat     # Windows run script
├── run.sh      # Linux/macOS run script
└── .gitattributes
```

## Requirements

- Java JDK
- MySQL Server
- MySQL Connector/J
- Visual Studio Code or another Java IDE

## Getting Started

### 1. Clone the repository

```bash
git clone https://github.com/nirajKP2007/Code-SMS-Student-Management-System.git
```

### 2. Open the project

Open the cloned folder in Visual Studio Code.

### 3. Configure MySQL

Start your MySQL server and configure the database connection details in the application.

Use the SQL files available in the `dbms` directory, if provided, to prepare the database.

### 4. Configure JDBC

Download MySQL Connector/J and add the connector JAR to the project's referenced libraries.

### 5. Run the application

**Windows:**
```bash
run.bat
```

**Linux/macOS:**
```bash
chmod +x run.sh
./run.sh
```

Make sure the database and JDBC configuration are ready before launching the application.

## Learning Objectives

This project helps demonstrate practical implementation of:

- Java programming and OOP concepts
- JDBC connectivity
- MySQL and SQL queries
- CRUD operations
- Relational database design
- Primary keys and foreign keys
- Exception handling
- Resource management

## Version History

| Version | Description |
|---|---|
| v0.05 | Student details lookup and class-wise/section-wise reports |
| v0.04 and earlier | Earlier development iterations |

## Future Improvements

- Additional reporting functionality
- Improved input validation
- Better application interface
- Further database and code optimizations

## Author

**Dev**

- GitHub: [@nirajKP2007](https://github.com/nirajKP2007)
- Portfolio: [devnirajkpradhan.com](https://devnirajkpradhan.com)

---

*Built with Java, JDBC, and MySQL as a hands-on software development project.*
