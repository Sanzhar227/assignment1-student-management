import java.util.Locale;

public class Main {
    public static void main(String[] args) {
        Student[] students = {
                new Student("Amina", "S001", "Computer Science"),
                new Student("Daniyar", "S002", "Information Systems"),
                new Student("Mira", "S003", "Data Science"),
                new Student("Arman", "S004", "Software Engineering"),
                new Student("Dana", "S005", "Cybersecurity")
        };

        double[] gpas = {3.80, 3.50, 3.20, 3.95, 3.49};
        int[] credits = {42, 60, 37, 51, 40};

        Course course = new Course("Object-Oriented Programming", "Dr. Lee", 6);

        System.out.println("=== Students ===");
        for (int i = 0; i < students.length; i++) {
            students[i].updateGPA(gpas[i]);
            students[i].addCredits(credits[i]);
            course.addStudent(students[i], i);
            System.out.println(students[i]);
        }

        System.out.println("\n=== Course results ===");
        System.out.println(course);
        System.out.printf(Locale.ROOT, "Average GPA: %.2f%n", course.courseAverageGPA());
        System.out.println("Highest credits: " + course.highestCreditStudent().getName());

        System.out.println("\n=== Array results ===");
        System.out.println("Highest GPA: " + getTopStudent(students).getName());
        System.out.println("Honors students: " + countHonors(students));
        System.out.println("Total credits: " + totalCredits(students));
    }

    public static Student getTopStudent(Student[] arr) {
        Student best = null;

        for (Student student : arr) {
            if (student != null && (best == null || student.getGpa() > best.getGpa())) {
                best = student;
            }
        }

        return best;
    }

    public static int countHonors(Student[] arr) {
        int count = 0;

        for (Student student : arr) {
            if (student != null && student.isHonors()) {
                count++;
            }
        }

        return count;
    }

    public static int totalCredits(Student[] arr) {
        int total = 0;

        for (Student student : arr) {
            if (student != null) {
                total += student.getCredits();
            }
        }

        return total;
    }
}
