# Assignment 1: Student Management System

## Project overview

This Java program creates five students, enrolls them in a course,
and calculates GPA and credit statistics.

The project applies encapsulation through private fields and validated methods. Arrays, loops, and conditions are used to process student records. The Course class demonstrates composition by storing Student objects in an array.

## Classes

- `Student` stores a student's name, ID, major, GPA, and credits.
  Its constructor starts GPA and credits at zero. Private fields
  are accessed through getters and changed through validated methods.
  A student qualifies for honors with a GPA of 3.5 or higher.
- `Course` has a `Student[]` roster. It adds students by index,
  calculates the average GPA, and finds the student with the most credits.
  Empty slots are skipped.
- `Main` creates the sample students and prints the results.
  `getTopStudent` finds the highest GPA, `countHonors` counts honors
  students, and `totalCredits` adds up their credits.

## How to run

```sh
cd src
javac *.java
java Main
```

## Results

- Enrollment: 5 of 6 places
- Average GPA: 3.59
- Highest credits: Daniyar (60)
- Highest GPA: Arman (3.95)
- Honors students: 3
- Total credits: 230

![Program output in IntelliJ IDEA](docs/screenshots/program-output.png)

## Reflection 

One thing I learned from this assignment is that an array's size is not always the number of students in it. My course has six slots, but only five students are enrolled. The last slot is null, so the program skips it and divides the GPA sum by five, not six. The main challenge was handling empty array slots correctly when calculating the average GPA and finding the student with the most credits.

I also learned why it helps to make fields private. For example, Main cannot change a student's GPA directly. Instead, it calls updateGPA(), which uses setGpa() to check that the value is between 0.0 and 4.0. This keeps the validation in one place and makes Main easier to read.
