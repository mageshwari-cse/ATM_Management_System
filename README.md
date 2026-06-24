# ATM Management System

A simple Java-based ATM management project that connects to a MySQL database and provides basic banking operations for a user account.

## Project Overview

This project is a console application that allows a user to:

- Check account balance
- Deposit money into an account
- Withdraw money from an account

The application uses JDBC and a MySQL database connection.

## Project Structure

- `java_Source/Main.java` - entry point and menu-driven user interface
- `java_Source/ATMService.java` - performs balance checks, deposits, and withdrawals
- `java_Source/DBConnection.java` - creates JDBC connection to the MySQL database
- `java_Source/Account.java` - account model class
- `java_Source/AccountDAO.java` - data access object for login and balance retrieval
- `java_Source/Transaction.java` - simple transaction record model
- `java_Source/lib/mysql-connector-j-9.7.0.jar` - MySQL JDBC driver library

## Prerequisites

- Java JDK installed (Java 8 or newer)
- MySQL server installed and running
- A database named `atm_db` with a table `accounts`
- Valid database credentials in `java_Source/DBConnection.java`

## Database Setup Example

Create a database and table using a SQL client or MySQL command line:

```sql
CREATE DATABASE atm_db;
USE atm_db;

CREATE TABLE accounts (
  account_number VARCHAR(50) PRIMARY KEY,
  pin VARCHAR(20),
  balance DOUBLE
);

INSERT INTO accounts (account_number, pin, balance) VALUES
('12345', '0000', 1000.00),
('67890', '1111', 500.00);
```

> Update `java_Source/DBConnection.java` if your MySQL connection URL, username, or password differ.

## Compile and Run

From the project root, run the following commands:

```bash
cd java_Source
javac -cp lib/mysql-connector-j-9.7.0.jar *.java
java -cp .;lib/mysql-connector-j-9.7.0.jar Main
```

On Windows, the classpath separator is `;`. If you run from another shell or OS, use `:`.

## Git Setup

To add this project to Git and create the first commit, use these commands from the project root:

```bash
git init
git add .
git commit -m "Initial commit: add ATM Management System"
```

If you already have a remote repository, add it and push:

```bash
git remote add origin <your-remote-url>
git branch -M main
git push -u origin main
```

## Notes

- The current code reads only the account number from the user. If you want login validation, use `AccountDAO` and prompt for PIN.
- Keep the database credentials secure and avoid committing actual production passwords.
- If you plan to build this project frequently, consider using a build tool like Maven or Gradle.
