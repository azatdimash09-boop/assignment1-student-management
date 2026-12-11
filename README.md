# Assignment 1: Object-Oriented Student Management System

**Author:** Azat Dinmukhamed  
**Group:** BDA-2601  
**Course:** Object-Oriented Programming (Java)

## A. Project Overview

This console application demonstrates Java fundamentals and object-oriented design through students and a course. `Student` represents academic data, `Course` holds student references in an array, and `Main` creates objects, changes their state, processes an array, and demonstrates invalid input handling. The program uses strings, numbers and booleans, conditions, loops, arrays, constructors, and instance and static methods.

Private fields provide data hiding; validation in constructors and setters supports encapsulation. Callers use methods such as `courseAverageGPA()` without needing to implement the calculation themselves (abstraction). A course has an array of student references, illustrating a has-a relationship. Students are created independently and can exist without a course.

## B. Class Descriptions

### Student

Private fields: `name`, `id`, `major`, `gpa`, and `credits`. The constructor takes a name, ID, and major and initializes GPA and credits to zero. Getters and validated setters provide access to all fields. `addCredits(int)` increases credits; `updateGPA(double)` sets the GPA; `isHonors()` checks whether GPA is at least 3.5; and `toString()` describes the student. Empty text, invalid GPA, negative credits, and overflowing credit additions are rejected.

### Course

The private fields are `courseName`, `instructor`, and a fixed-size `Student[]`. The constructor takes the name, instructor, and capacity. `addStudent(Student, int)` inserts into an empty valid slot; `courseAverageGPA()` averages enrolled students; `highestCreditStudent()` finds the student with the most credits; and `toString()` displays the course and slots. Empty courses return 0.0 for the average and `null` for the highest-credit student. The array returned by `getStudents()` is a shallow copy: its slots cannot modify the course, but its student objects are shared.

### Main

The driver creates six students, updates and prints their data, then calls the separate static methods `getTopStudent`, `countHonors`, and `totalCredits`. It creates a five-slot course, prints its summary and calculations, and demonstrates exceptions. Null array entries are skipped; ties for a maximum return the first encountered student. A credit total beyond the `int` range throws `ArithmeticException` rather than silently overflowing.

## C. Instructions to Compile and Run

Install a JDK (Java Development Kit), version 8 or newer. From the repository root, run these commands in Windows PowerShell, macOS Terminal, or Linux shell:

```text
javac -d out src/Student.java src/Course.java src/Main.java
java -cp out Main
```

`out` contains generated class files and is ignored by Git. The program uses fixed example data and does not require input. The expected calculations are:

| Calculation | Result |
| --- | --- |
| Highest GPA | Alina Nurlanova, 3.95 |
| Honors students | 3 of 6 |
| Total credits | 355 |
| Highest credits in course | Timur Akhmetov, 90 |
| Course average GPA | 3.49 |

## D. Screenshots

The screenshot below shows an actual run, including student creation and updates, array processing, course results, and error handling. The [captured text output](docs/program-output.txt) is also available for reference.

![Program output showing students, course results, and error handling](docs/screenshots/program-output.png)

## E. Reflection

This project illustrates how classes group data with behavior and how arrays and loops can be used to find maxima, count matching students, and calculate totals and averages. Encapsulation makes it possible to apply GPA and credit validation in one place instead of repeating it wherever student data changes.

The main challenges were handling empty slots, an empty course, invalid indexes, and invalid academic values. Explicit checks prevent division by zero and invalid state, while descriptive exceptions make failures easier to understand. The course keeps its array private, although student objects remain shared and can be updated through their validated methods.
