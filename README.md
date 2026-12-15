# Assignment 1:
## A. Project Overview
This project is a small Java program that manages students and a course. It has three classes:

- `Student` stores information about one student (name, ID, major, GPA, credits).
- `Course` stores an array of students and calculates the average GPA and the student with the most credits.
- `Main` is the driver program. It creates students, changes their GPA and credits, creates a course and processes an array of students.

The project uses what we learned in class: variables and data types, conditions (`if`), loops (`for`), arrays, classes and objects, constructors, methods, encapsulation (private fields with getters and setters) and composition (a `Course` contains `Student` objects).

## B. Class Descriptions

### Student
- **Fields (all private):** `name`, `id`, `major`, `gpa`, `credits`.
- **Constructor:** `Student(name, id, major)` sets the name, ID and major, and sets `gpa = 0.0` and `credits = 0`.
- **Methods:**
  - getters and setters for all fields (the GPA and credits setters check that the values are valid);
  - `addCredits(int c)` adds credits;
  - `updateGPA(double newGPA)` changes the GPA;
  - `isHonors()` returns `true` if GPA is 3.5 or higher;
  - `toString()` returns the student's information as text.

### Course
- **Fields (all private):** `courseName`, `instructor`, `students[]` (an array of `Student` objects).
- **Constructor:** `Course(courseName, instructor, size)` creates the course and an empty array of the given size.
- **Methods:**
  - `addStudent(Student s, int index)` puts a student into the array (it checks that the index is correct);
  - `courseAverageGPA()` calculates the average GPA;
  - `highestCreditStudent()` returns the student with the most credits;
  - `toString()` returns a short summary of the course.
- **Composition:** a `Course` *has* students inside it. The `Student` objects are stored in the `students` array of the `Course` class.

### Main
Contains the `main` method and three static methods: `topStudent` (student with the highest GPA), `countHonors` (number of honors students) and `allCredits` (sum of all credits).

## C. Instructions to Compile and Run
```
cd src
javac *.java
java Main
```

## D. Screenshots
![Code and program output](docs/screenshots/output.png)

## E. Reflection
In this assignment I learned how to create classes and objects in Java and how to connect them with each other. I practiced writing constructors, getters and setters, and working with arrays of objects and loops. I also learned how to use Git and GitHub to organize a project and write a README report.

The most difficult part was understanding how the `Course` class works with an array of `Student` objects and how to avoid errors, for example when the index is wrong or an array cell is empty. Encapsulation is useful because the data is protected: other classes can change it only through methods, and the methods can check that the values are correct. OOP makes the code more organized, easier to read and easier to reuse.
