import java.util.Locale;
import java.util.Objects;

/** Demonstrates the student and course classes with a fixed sample dataset. */
public class Main {
    public static void main(String[] args) {
        Student[] students = {
            new Student("Amina Sadykova", "S001", "Computer Science"),
            new Student("Daniel Kim", "S002", "Information Systems"),
            new Student("Maya Chen", "S003", "Data Science"),
            new Student("Elena Petrova", "S004", "Software Engineering"),
            new Student("Omar Ali", "S005", "Cybersecurity")
        };
        double[] gpas = {3.82, 3.50, 2.91, 3.95, 3.49};
        int[] earnedCredits = {62, 69, 48, 56, 44};

        // Deliberately leave one slot free to demonstrate a partially filled roster.
        Course course = new Course("Object-Oriented Programming", "Dr. Morgan Lee", 6);
        System.out.println("=== Student Records ===");
        for (int i = 0; i < students.length; i++) {
            Student student = students[i];
            student.updateGPA(gpas[i]);
            student.addCredits(earnedCredits[i]);
            course.addStudent(student, i);
            System.out.println(student);
        }

        System.out.println("\n=== Course Summary ===");
        System.out.println(course);
        System.out.printf(Locale.ROOT, "Average GPA: %.2f%n", course.courseAverageGPA());
        Student highestCredits = course.highestCreditStudent();
        System.out.printf("Highest-credit student: %s (%d credits)%n",
                highestCredits.getName(), highestCredits.getCredits());

        System.out.println("\n=== Student Array Statistics ===");
        Student top = getTopStudent(students);
        System.out.printf(Locale.ROOT, "Highest GPA: %s (%.2f)%n", top.getName(), top.getGpa());
        System.out.println("Honors students: " + countHonors(students));
        System.out.println("Total credits: " + totalCredits(students));
    }

    public static Student getTopStudent(Student[] arr) {
        Objects.requireNonNull(arr, "Student array cannot be null.");
        Student top = null;
        for (Student student : arr) {
            if (student != null && (top == null || student.getGpa() > top.getGpa())) {
                top = student;
            }
        }
        return top;
    }

    public static int countHonors(Student[] arr) {
        Objects.requireNonNull(arr, "Student array cannot be null.");
        int count = 0;
        for (Student student : arr) {
            if (student != null && student.isHonors()) {
                count++;
            }
        }
        return count;
    }

    public static int totalCredits(Student[] arr) {
        Objects.requireNonNull(arr, "Student array cannot be null.");
        int total = 0;
        for (Student student : arr) {
            if (student != null) {
                total = Math.addExact(total, student.getCredits());
            }
        }
        return total;
    }
}
