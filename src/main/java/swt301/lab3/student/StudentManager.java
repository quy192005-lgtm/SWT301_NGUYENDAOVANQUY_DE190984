package swt301.lab3.student;

import java.util.HashMap;
import java.util.Map;

public class StudentManager {

    private final Map<Integer, Student> students = new HashMap<>();

    public void addStudent(int id, String name, double gpa) {
        if (students.containsKey(id)) {
            throw new IllegalArgumentException("Student ID already exists");
        }

        Student student = new Student(id, name, gpa);
        students.put(id, student);
    }

    public boolean deleteStudent(int id) {
        return students.remove(id) != null;
    }

    public Student getStudent(int id) {
        return students.get(id);
    }

    public void updateGpa(int id, double newGpa) {
        Student student = students.get(id);

        if (student == null) {
            throw new IllegalArgumentException("Student not found");
        }

        student.setGpa(newGpa);
    }

    public double getAverageGpa() {
        if (students.isEmpty()) {
            throw new IllegalStateException("No students available");
        }

        double total = 0;

        for (Student student : students.values()) {
            total += student.getGpa();
        }

        return total / students.size();
    }

    public boolean isHonorStudent(int id) {
        Student student = students.get(id);

        if (student == null) {
            throw new IllegalArgumentException("Student not found");
        }

        return student.getGpa() >= 3.5;
    }

    public int getTotalStudents() {
        return students.size();
    }
}