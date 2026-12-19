# Student Management System

A console application built with Java, JDBC and MySQL that performs CRUD operations on student records.

## Features
- Add a student
- View all students
- Update student marks
- Delete a student

## Technologies
- Java (JDK 17+)
- JDBC
- MySQL and MySQL Workbench
- VS Code

## Database Setup
Run `database.sql` in MySQL Workbench to create the `student_db` database and the `students` table.

## How to Run
1. Download MySQL Connector/J and add the jar to the project.
2. Open `DBConnection.java` and enter your MySQL password.
3. Run `Main.java` and use the menu.

## Project Structure
- `DBConnection.java`: connects to MySQL
- `Student.java`: student model class
- `StudentDAO.java`: database operations
- `Main.java`: menu and user input
