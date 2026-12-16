public class Student {
    private String name;
    private String id;
    private String major;
    private double gpa;
    private int credits;

    public Student(String name, String id, String major) {
        this.name = requireText(name);
        this.id = requireText(id);
        this.major = requireText(major);
        this.gpa = 0.0;
        this.credits = 0;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = requireText(name);
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = requireText(id);
    }

    public String getMajor() {
        return major;
    }

    public void setMajor(String major) {
        this.major = requireText(major);
    }

    public double getGpa() {
        return gpa;
    }

    public void setGpa(double gpa) {
        if (!Double.isFinite(gpa) || gpa < 0.0 || gpa > 4.0) {
            throw new IllegalArgumentException("GPA must be between 0.0 and 4.0.");
        }
        this.gpa = gpa;
    }

    public int getCredits() {
        return credits;
    }

    public void setCredits(int credits) {
        if (credits < 0) {
            throw new IllegalArgumentException("Credits cannot be negative.");
        }
        this.credits = credits;
    }

    public void addCredits(int c) {
        if (c < 0) {
            throw new IllegalArgumentException("Added credits cannot be negative.");
        }
        credits = Math.addExact(credits, c);
    }

    public void updateGPA(double newGPA) {
        setGpa(newGPA);
    }

    public boolean isHonors() {
        return gpa >= 3.5;
    }

    @Override
    public String toString() {
        return name + " (" + id + ") | Major: " + major
                + " | GPA: " + gpa + " | Credits: " + credits;
    }

    private static String requireText(String text) {
        if (text == null || text.isBlank()) {
            throw new IllegalArgumentException("Text fields cannot be empty.");
        }
        return text;
    }
}
