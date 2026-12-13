# Assignment 1: Object-Oriented Student Management System

## Project overview

This Java console program creates five sample students, enrolls them in a course, and reports academic statistics. It uses classes and constructors to model records, private fields and public methods to protect state, and loops and conditionals to process arrays of objects. The program uses in-memory sample data and needs no external libraries or database.

## Class descriptions

| Class | Responsibility |
| --- | --- |
| `Student` | Stores private `name`, `id`, `major`, `gpa`, and `credits` fields. The constructor accepts `name`, `id`, and `major` and starts GPA and credits at zero. Getters and setters provide controlled access. `addCredits(int)` adds earned credits, `updateGPA(double)` delegates to the validated GPA setter, `isHonors()` checks for a GPA of at least 3.50, and `toString()` formats a complete student record. |
| `Course` | Stores a name, instructor, and private fixed-capacity `Student[]` roster. The constructor creates the array using the requested capacity. `addStudent(Student, int)` fills an empty slot at a zero-based index. `courseAverageGPA()` averages enrolled students' GPAs; `highestCreditStudent()` returns the enrolled student with the most credits; `toString()` summarizes the instructor and enrollment. |
| `Main` | Creates five students, updates their GPA and credits, fills five of six course slots, and prints the records and both sets of statistics. The static `getTopStudent`, `countHonors`, and `totalCredits` methods calculate the highest GPA, honors count, and combined credits from a `Student[]`. |

**Has-a relationship:** A `Course` owns its roster array but stores references to `Student` objects created by `Main`; it does not own the students' lifetimes. The course can see a student's updated GPA or credits, but the private array cannot be changed directly from outside `Course`.

**Validation and edge cases:** Names, IDs and majors cannot be blank; GPA must be finite and between 0.0 and 4.0; credits cannot be negative. `Course` rejects out-of-range indices, null students, and attempts to overwrite occupied slots. Calculations skip empty slots; an empty course returns `0.0` for the average and `null` for the highest-credit student. An empty student array likewise has no top student and zero honors/credits. Ties return the first student in array order. Each statistic scans its array once, using O(n) time and O(1) extra space.

## Compile and run

With JDK 11 or newer, run these commands from the repository root:

```sh
cd src
javac *.java
java Main
```

Optional regression checks (run from the repository root):

```sh
javac -d out src/*.java tests/*.java
java -ea -cp out StudentManagementTest
```

## Screenshot and results

![Terminal screenshot showing compilation, five student records, course summary, and array statistics](docs/screenshots/program-output.png)

| Metric | Result |
| --- | --- |
| Course enrollment | 5 of 6 slots |
| Average GPA | 17.67 ÷ 5 = 3.534, printed as **3.53** |
| Highest-credit student | **Daniel Kim**, 69 credits |
| Highest GPA | **Elena Petrova**, 3.95 |
| Honors students | **3**; Daniel's 3.50 qualifies, Omar's 3.49 does not |
| Total credits | 62 + 69 + 48 + 56 + 44 = **279** |

## Reflection

A key lesson from this project is that an array's capacity is not the same thing as the number of records it contains. The sixth roster slot is deliberately empty: dividing the GPA sum by six instead of five would incorrectly lower the average from 3.53 to 2.95. Checking for empty slots also prevents null dereferences when finding the highest-credit student. The 3.50 and 3.49 examples illustrate why the exact comparison at a threshold matters.

Encapsulation keeps data rules in the classes that own the data. `Student` validates a GPA whether it arrives through the setter or through `updateGPA`, so the driver does not have to repeat that check. `Course` controls enrollment without exposing its array. That separation makes it possible to test validation, roster calculations, and the driver statistics independently.
