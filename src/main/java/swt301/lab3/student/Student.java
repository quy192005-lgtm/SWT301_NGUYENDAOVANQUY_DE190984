package swt301.lab3.student;

public class Student {

    private final int id;
    private String name;
    private double gpa;

    public Student(int id, String name, double gpa) {
        if (id <= 0) {
            throw new IllegalArgumentException("Student ID must be greater than 0");
        }

        setName(name);
        setGpa(gpa);

        this.id = id;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public double getGpa() {
        return gpa;
    }

    public void setName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Student name must not be empty");
        }

        this.name = name.trim();
    }

    public void setGpa(double gpa) {
        if (!Double.isFinite(gpa) || gpa < 0 || gpa > 4.0) {
            throw new IllegalArgumentException("GPA must be between 0 and 4.0");
        }

        this.gpa = gpa;
    }

    @Override
    public String toString() {
        return "Student{id=" + id + ", name='" + name + "', gpa=" + gpa + "}";
    }
}
