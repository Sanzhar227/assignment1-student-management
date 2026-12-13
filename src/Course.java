/** A course with a fixed-capacity roster. Unoccupied slots hold null. */
public class Course {
    private final String courseName;
    private final String instructor;
    private final Student[] students;

    public Course(String courseName, String instructor, int size) {
        if (courseName == null || courseName.isBlank()) {
            throw new IllegalArgumentException("Course name cannot be blank.");
        }
        if (instructor == null || instructor.isBlank()) {
            throw new IllegalArgumentException("Instructor cannot be blank.");
        }
        if (size < 0) {
            throw new IllegalArgumentException("Course capacity cannot be negative.");
        }
        this.courseName = courseName.strip();
        this.instructor = instructor.strip();
        students = new Student[size];
    }

    public void addStudent(Student s, int index) {
        if (index < 0 || index >= students.length) {
            throw new IndexOutOfBoundsException("Invalid roster index: " + index);
        }
        if (s == null) {
            throw new IllegalArgumentException("Student cannot be null.");
        }
        if (students[index] != null) {
            throw new IllegalStateException("Roster slot " + index + " is already occupied.");
        }
        students[index] = s;
    }

    public double courseAverageGPA() {
        double sum = 0.0;
        int count = 0;
        for (Student student : students) {
            if (student != null) {
                sum += student.getGpa();
                count++;
            }
        }
        return count == 0 ? 0.0 : sum / count;
    }

    public Student highestCreditStudent() {
        Student highest = null;
        for (Student student : students) {
            if (student != null && (highest == null || student.getCredits() > highest.getCredits())) {
                highest = student;
            }
        }
        return highest;
    }

    @Override
    public String toString() {
        int count = 0;
        for (Student student : students) {
            if (student != null) {
                count++;
            }
        }
        return String.format("%s | Instructor: %s | Enrolled: %d/%d",
                courseName, instructor, count, students.length);
    }
}
