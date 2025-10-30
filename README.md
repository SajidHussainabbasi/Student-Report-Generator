# 🧮 Student Report Generator

## 🧩 Description
A simple **Java console application** that generates **student grade reports** in CSV format using a **PostgreSQL database**.  
This project demonstrates how to fetch data using **JDBC**, export it to CSV using **OpenCSV**, and calculate **average grades per student** in a modular and maintainable way through **Maven**.

The system allows users to:
- Fetch all student records from the database
- Generate a detailed CSV report with all subjects and grades
- Display total average grade per student
- View the report directly in the console

All interactions are handled through a **console interface**, and all data is persisted inside the `schooldb` PostgreSQL database.

---

## 💡 Concepts Used
- **JDBC** for connecting and querying PostgreSQL databases
- **OpenCSV Library** for CSV file writing
- **Object-Oriented Programming (OOP)** principles for modular design
- **Maven** for project management and dependency handling
- Modular design using multiple classes:
    - `Student.java` – defines the Student model
    - `StudentDAO.java` – handles database queries
    - `ReportService.java` – generates CSV reports and prints averages
    - `DBUtil.java` – manages JDBC connection setup
    - `MainApp.java` – main application entry point
- Error handling for database and file-related exceptions

---

## ⚙️ Features
- **Fetch Student Records** – retrieve all students and their grades from the database
- **Generate CSV Report** – export grades and averages to `report.csv`
- **Display Average Grades** – print a neatly formatted summary of student averages in the console
- **Sort by Average** – student averages displayed in descending order
- Modular, maintainable design with clear separation of concerns
- Compatible with any PostgreSQL setup via configurable `DBUtil.java` parameters

---

## 🧑‍💻 Developed By
**Name:** Sajid Hussain  
**Project:** 🧮 Student Report Generator  
**Language:** ☕ Java  
**Date:** 30 October 2025
