public class Course {
    private String courseName;
    private String instructor;
    private Student[] students;

    public Course(String courseName, String instructor, int size) {
        if (size < 0) {
            throw new IllegalArgumentException("Course size cannot be negative.");
        }
        this.courseName = courseName;
        this.instructor = instructor;
        this.students = new Student[size];
    }

    public void addStudent(Student s, int index) {
        if (index < 0 || index >= students.length) {
            throw new IndexOutOfBoundsException("Invalid index: " + index);
        }
        if (s == null) {
            throw new IllegalArgumentException("Student cannot be null.");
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

        if (count == 0) {
            return 0.0;
        }
        return sum / count;
    }

    public Student highestCreditStudent() {
        Student best = null;

        for (Student student : students) {
            if (student != null) {
                if (best == null || student.getCredits() > best.getCredits()) {
                    best = student;
                }
            }
        }

        return best;
    }

    @Override
    public String toString() {
        int count = 0;
        for (Student student : students) {
            if (student != null) {
                count++;
            }
        }

        return courseName + " | Instructor: " + instructor
                + " | Enrolled: " + count + "/" + students.length;
    }
}
