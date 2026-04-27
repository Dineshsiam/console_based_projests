# Console-Based Projects — Java

This repository contains Java console applications built to demonstrate core Object-Oriented Programming concepts, database integration using JDBC, and real-world system design without using any GUI frameworks.


## Projects

### Banking Management System
A console-based banking application that simulates core banking operations with MySQL database integration.

Features:
- Create and manage customer accounts
- Deposit, withdraw, and transfer funds
- View account details and transaction history
- Basic authentication system
- Persistent data storage using JDBC

Concepts Used:
- Object-Oriented Programming (Encapsulation, Inheritance)
- JDBC for database interaction
- Exception handling and input validation


### Library Management System
A terminal-based system to manage books, members, and borrowing operations with database support.

Features:
- Add, update, and delete books
- Manage library members
- Issue and return books
- Search functionality
- Persistent storage using JDBC

Concepts Used:
- OOP and modular design
- CRUD operations using JDBC
- Database schema design


## Tech Stack

- Java (Core)
- MySQL
- JDBC (mysql-connector)
- Console-based interface


## Getting Started

### Prerequisites
- Java JDK 8 or above
- MySQL Server
- MySQL Connector JAR file

### Setup

1. Clone the repository:
   git clone https://github.com/Dineshsiam/console_based_projests.git

2. Configure database:
   - Create the required database
   - Update database credentials in the code

3. Compile and run:

   Banking System:
   cd Banking
   javac -cp ../mysql-connector-j-9.5.0.jar *.java
   java -cp .:../mysql-connector-j-9.5.0.jar Main

   Library Management System:
   cd ../LibraryManagement
   javac -cp ../mysql-connector-j-9.5.0.jar *.java
   java -cp .:../mysql-connector-j-9.5.0.jar Main

   Note: On Windows, replace ':' with ';' in classpath.


## Learning Outcomes

- Designing real-world systems using OOP
- Integrating Java applications with databases
- Writing modular and maintainable code
- Handling user input and exceptions effectively
