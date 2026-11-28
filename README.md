# Student Database Application in Java

A console-based Java mini project made for my **BCA assignment** to manage student records, course enrollment and tuition fees.

**Author:** Harshita Sodha

## Features

1. Add any number of new students (first name, last name, BCA year)
2. Every student gets a unique **5-digit ID** – the first digit is the BCA year (e.g. `11001` = Year 1)
3. Enroll a student in courses:
   - Programming in C
   - Java Programming
   - Database Management System
   - Data Structures
   - Web Technology
   - Computer Networks
4. Each course costs **Rs. 1500**
5. View tuition balance and pay tuition (full or partial)
6. Show student status: name, ID, year, courses enrolled and balance
7. List all students in a table
8. Input validation (invalid numbers, wrong IDs, duplicate enrollment, wrong payment)

## Concepts Used

- Classes and objects, encapsulation (private fields, getters)
- `static` variables (ID generation) and constants
- `ArrayList` collection
- Loops, `switch`, methods
- Exception handling (`NumberFormatException`)
- `Scanner` for input

## Project Structure

```
Student_Database_Application_Java/
├── src/
│   ├── Student.java
│   └── StudentDatabaseApp.java
└── README.md
```

## How to Run

**Using command line**
```bash
cd src
javac Student.java StudentDatabaseApp.java
java StudentDatabaseApp
```

**Using IntelliJ IDEA / Eclipse / VS Code**
1. Clone or download this repository
2. Open the folder as a project
3. Open `StudentDatabaseApp.java` and click **Run**

## Sample Output

```
====================================
   STUDENT DATABASE APPLICATION
        BCA Mini Project
====================================

1. Add new students
2. Enroll a student in a course
...
Enter your choice: 1
How many new students do you want to add? 1
First name: Harshita
Last name : Sodha
BCA year (1, 2 or 3): 2
Added! Student ID = 21001
```

## Future Improvements

- Store data permanently using a file or MySQL (JDBC)
- GUI using Java Swing
- Login for admin and students
