# Employee Management System

A simple menu-based console Java application.

## Features
1. **Add an Employee** — enter Employee ID, Name, Age, and Salary; the record is saved to `employees.txt`.
2. **Display All** — reads `employees.txt` and prints all stored employee records as a report.
3. **Exit** — closes the application.

## Files
- `src/EmployeeManagementSystem.java` — the full source code.
- `employees.txt` — created automatically in the folder you run the program from (holds saved records).

## How to Compile and Run

Open a terminal in the `src` folder and run:

```
javac EmployeeManagementSystem.java
java EmployeeManagementSystem
```

## Sample Interaction

```
Main Menu
1. Add an Employee
2. Display All
3. Exit
1
Enter Employee ID: 120
Enter Employee Name: Sudhir
Enter Employee Age: 33
Enter Employee Salary: 90000
Main Menu
1. Add an Employee
2. Display All
3. Exit
2
----Report-----
120 Sudhir 33 90000.0
----End of Report-----
Main Menu
1. Add an Employee
2. Display All
3. Exit
3
Exiting application. Goodbye!
```

## Notes
- Employee records persist between runs since they're stored in `employees.txt` in the same directory as the program.
- Input is validated for numeric fields (ID, Age, Salary) — invalid entries prompt the user to try again.
