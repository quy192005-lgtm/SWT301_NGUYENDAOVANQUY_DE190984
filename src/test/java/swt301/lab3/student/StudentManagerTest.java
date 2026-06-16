package swt301.lab3.student;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class StudentManagerTest {

    @Test
    void addStudentShouldIncreaseTotalStudents() {
        StudentManager manager = new StudentManager();

        manager.addStudent(1, "Nguyen Van A", 3.5);

        assertEquals(1, manager.getTotalStudents());
    }

    @Test
    void getStudentShouldReturnCorrectStudent() {
        StudentManager manager = new StudentManager();

        manager.addStudent(1, "Nguyen Van A", 3.5);

        Student student = manager.getStudent(1);

        assertNotNull(student);
        assertEquals(1, student.getId());
        assertEquals("Nguyen Van A", student.getName());
        assertEquals(3.5, student.getGpa());
    }

    @Test
    void addStudentShouldTrimStudentName() {
        StudentManager manager = new StudentManager();

        manager.addStudent(1, " Nguyen Van A ", 3.5);

        assertEquals("Nguyen Van A", manager.getStudent(1).getName());
    }

    @Test
    void deleteStudentShouldRemoveStudent() {
        StudentManager manager = new StudentManager();

        manager.addStudent(1, "Nguyen Van A", 3.5);

        boolean deleted = manager.deleteStudent(1);

        assertTrue(deleted);
        assertNull(manager.getStudent(1));
        assertEquals(0, manager.getTotalStudents());
    }

    @Test
    void updateGpaShouldChangeStudentGpa() {
        StudentManager manager = new StudentManager();

        manager.addStudent(1, "Nguyen Van A", 3.0);
        manager.updateGpa(1, 3.8);

        assertEquals(3.8, manager.getStudent(1).getGpa());
    }

    @Test
    void getAverageGpaShouldReturnCorrectValue() {
        StudentManager manager = new StudentManager();

        manager.addStudent(1, "Nguyen Van A", 3.0);
        manager.addStudent(2, "Tran Thi B", 4.0);

        assertEquals(3.5, manager.getAverageGpa());
    }

    @Test
    void isHonorStudentShouldReturnTrueWhenGpaIsHighEnough() {
        StudentManager manager = new StudentManager();

        manager.addStudent(1, "Nguyen Van A", 3.5);

        assertTrue(manager.isHonorStudent(1));
    }

    @Test
    void isHonorStudentShouldReturnFalseWhenGpaIsLowerThanRequired() {
        StudentManager manager = new StudentManager();

        manager.addStudent(1, "Nguyen Van A", 3.4);

        assertFalse(manager.isHonorStudent(1));
    }

    @Test
    void addStudentShouldThrowExceptionWhenIdAlreadyExists() {
        StudentManager manager = new StudentManager();

        manager.addStudent(1, "Nguyen Van A", 3.5);

        assertThrows(IllegalArgumentException.class,
                () -> manager.addStudent(1, "Tran Thi B", 3.0));
    }

    @Test
    void addStudentShouldThrowExceptionWhenGpaIsInvalid() {
        StudentManager manager = new StudentManager();

        assertThrows(IllegalArgumentException.class,
                () -> manager.addStudent(1, "Nguyen Van A", 5.0));
    }

    @Test
    void addStudentShouldThrowExceptionWhenGpaIsNotFinite() {
        StudentManager manager = new StudentManager();

        assertThrows(IllegalArgumentException.class,
                () -> manager.addStudent(1, "Nguyen Van A", Double.NaN));
    }

    @Test
    void updateGpaShouldThrowExceptionWhenStudentNotFound() {
        StudentManager manager = new StudentManager();

        assertThrows(IllegalArgumentException.class,
                () -> manager.updateGpa(99, 3.5));
    }

    @Test
    void getAverageGpaShouldThrowExceptionWhenNoStudentAvailable() {
        StudentManager manager = new StudentManager();

        assertThrows(IllegalStateException.class, manager::getAverageGpa);
    }
}
