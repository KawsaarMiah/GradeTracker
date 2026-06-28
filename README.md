# Student Grade Tracker

A Java console application for managing student records and grades. Built using ArrayLists, search/sort algorithms, and exception handling.

## Features

- Add and remove students with unique IDs
- Record multiple grades per student
- Calculate averages, letter grades, highest/lowest scores
- Search students by name (partial match)
- Sort students by average using Bubble Sort
- Print class-wide statistics

## How to Run

1. Navigate to the `src/` directory
2. Compile:
```
javac *.java
```
3. Run:
```
java Main
```

## Project Structure

| File | Description |
|------|-------------|
| `Student.java` | Holds student info and grade list, computes stats |
| `GradeBook.java` | Manages student roster, search, sort, class stats |
| `Main.java` | Interactive menu to drive all functionality |

## Concepts Used

- ArrayList for dynamic data storage
- Bubble sort for ranking students
- Linear search by name (partial match support)
- Exception handling for invalid grade input (out of 0-100 range)
- String formatting for clean console output
