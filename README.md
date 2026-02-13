# Employee Management System

A Java-based command-line application for managing employee records. This system allows users to perform CRUD operations (Create, Read, Update, Delete) on employee data, generate salary reports, and persist data to a file.

## Features

- **Add Employee**: Register new employees with ID, name, department, position, and salary
- **View All Employees**: Display all employees in a formatted table
- **Search Employee**: Find employees by ID, name, or department
- **Update Employee**: Modify employee salary information
- **Delete Employee**: Remove employee records from the system
- **Generate Reports**: View salary statistics including:
  - Total number of employees
  - Total salary expenditure
  - Average salary
  - Highest and lowest paid employees
  - Department-wise breakdown
- **Save/Load Data**: Persist employee data to file and load on startup

## File Structure

```
Employee Management System/
├── data/
│   └── employees.txt          # Employee data storage (CSV format)
├── docs/            
│   ├── Employee_Management_System_Project_Documentation.pdf  # Documentation file (PDF format)
├── reports/
│   └── Employee_Management_Report.docx
├── src/
│   ├── Employee.java                  # Employee model class
│   ├── EmployeeFileHandler.java      # File I/O operations
│   ├── EmployeeManagementSystem.java  # Main application
│   ├── EmployeeReportGenerator.java   # Report generation
└── README.md                 # This file
```

## How to Run

1. **Compile the Java files**:
   
```
bash
   javac src/*.java
   
```

2. **Run the application**:
   
```
bash
   java -cp src EmployeeManagementSystem
   
```

3. **Follow the on-screen menu** to perform various operations.

## Data Storage

Employee data is stored in `data/employees.txt` in CSV format:
```
id,name,department,position,salary,joinDate
```

Example:
```
E001,John Doe,Engineering,Software Engineer,50000.0,2024-01-15
E002,Jane Smith,Marketing,Marketing Manager,55000.0,2023-06-20
```

## Requirements

- Java Development Kit (JDK) 8 or higher
- No external dependencies required (uses only Java standard library)

## Menu Options

```
=== EMPLOYEE MANAGEMENT SYSTEM ===
1. Add New Employee
2. View All Employees
3. Search Employee
4. Update Employee
5. Delete Employee
6. Generate Reports
7. Save to File
8. Load from File
9. Exit
```

## Author

Created as a basic Employee Management System demonstration project.
