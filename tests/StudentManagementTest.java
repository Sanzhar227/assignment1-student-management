/** Dependency-free regression checks. Run with java -ea to enable assertions. */
public class StudentManagementTest {
    public static void main(String[] args) {
        testStudent();
        testCourse();
        testArrayProcessing();
        System.out.println("PASS: student validation, course calculations, and array processing");
    }

    private static void testStudent() {
        Student student = new Student(" Sam Reed ", "S006", "Mathematics");
        assert student.getName().equals("Sam Reed");
        assert student.getId().equals("S006");
        assert student.getMajor().equals("Mathematics");
        assert student.getGpa() == 0.0 && student.getCredits() == 0;
        student.setName("Sam Rivera");
        student.setId("S007");
        student.setMajor("Physics");
        student.setGpa(3.49);
        assert !student.isHonors();
        student.updateGPA(3.50);
        assert student.isHonors();
        student.setCredits(20);
        student.addCredits(10);
        assert student.getCredits() == 30;
        assert student.toString().equals("Sam Rivera (S007) | Physics | GPA: 3.50 | Credits: 30 | Honors");

        expect(IllegalArgumentException.class, () -> student.updateGPA(Double.NaN));
        expect(IllegalArgumentException.class, () -> student.setGpa(Double.POSITIVE_INFINITY));
        expect(IllegalArgumentException.class, () -> student.setGpa(4.01));
        expect(IllegalArgumentException.class, () -> student.setGpa(-0.01));
        expect(IllegalArgumentException.class, () -> student.setCredits(-1));
        expect(IllegalArgumentException.class, () -> student.addCredits(-1));
        expect(IllegalArgumentException.class, () -> student.setId("  "));
        expect(IllegalArgumentException.class, () -> new Student(null, "S008", "Physics"));
        assert student.getGpa() == 3.5 && student.getCredits() == 30;
        student.setCredits(Integer.MAX_VALUE);
        expect(ArithmeticException.class, () -> student.addCredits(1));
        assert student.getCredits() == Integer.MAX_VALUE;
    }

    private static void testCourse() {
        expect(IllegalArgumentException.class, () -> new Course("Java", "Dr. Lee", -1));
        expect(IllegalArgumentException.class, () -> new Course("", "Dr. Lee", 1));
        Course course = new Course("Java", "Dr. Lee", 4);
        assert course.courseAverageGPA() == 0.0;
        assert course.highestCreditStudent() == null;
        Student first = makeStudent("First", 3.5, 40);
        Student second = makeStudent("Second", 2.5, 40);
        course.addStudent(first, 1);
        course.addStudent(second, 3);
        assert course.courseAverageGPA() == 3.0;
        assert course.highestCreditStudent() == first;
        assert course.toString().contains("Enrolled: 2/4");
        second.addCredits(1);
        assert course.highestCreditStudent() == second;
        expect(IndexOutOfBoundsException.class, () -> course.addStudent(first, -1));
        expect(IndexOutOfBoundsException.class, () -> course.addStudent(first, 4));
        expect(IllegalArgumentException.class, () -> course.addStudent(null, 0));
        expect(IllegalStateException.class, () -> course.addStudent(second, 1));
        assert course.courseAverageGPA() == 3.0;
    }

    private static void testArrayProcessing() {
        Student first = makeStudent("First", 3.5, 12);
        Student second = makeStudent("Second", 3.5, 18);
        Student third = makeStudent("Third", 3.49, 20);
        Student[] students = {null, first, second, third};
        assert Main.getTopStudent(students) == first;
        assert Main.countHonors(students) == 2;
        assert Main.totalCredits(students) == 50;
        assert Main.getTopStudent(new Student[0]) == null;
        assert Main.countHonors(new Student[0]) == 0;
        assert Main.totalCredits(new Student[0]) == 0;
        expect(ArithmeticException.class, () -> Main.totalCredits(new Student[] {
            makeStudent("Max", 0.0, Integer.MAX_VALUE), third
        }));
    }

    private static Student makeStudent(String name, double gpa, int credits) {
        Student student = new Student(name, name, "Mathematics");
        student.updateGPA(gpa);
        student.addCredits(credits);
        return student;
    }

    private static void expect(Class<? extends RuntimeException> type, Runnable operation) {
        try {
            operation.run();
        } catch (RuntimeException exception) {
            if (type.isInstance(exception)) {
                return;
            }
            throw new AssertionError("Expected " + type.getSimpleName(), exception);
        }
        throw new AssertionError("Expected " + type.getSimpleName());
    }
}
