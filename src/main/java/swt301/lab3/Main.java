package swt301.lab3;

import swt301.lab3.cart.ShoppingCart;
import swt301.lab3.grade.GradeCalculator;
import swt301.lab3.student.StudentManager;

public class Main {

    public static void main(String[] args) {
        runGradeCalculatorDemo();
        runShoppingCartDemo();
        runStudentManagerDemo();
    }

    private static void runGradeCalculatorDemo() {
        System.out.println("===== GradeCalculator =====");

        GradeCalculator calculator = new GradeCalculator();
        calculator.printResult(new int[] {80, 90, 100});
    }

    private static void runShoppingCartDemo() {
        System.out.println();
        System.out.println("===== ShoppingCart =====");

        ShoppingCart cart = new ShoppingCart();
        cart.addItem("Book", 50.0, 2);

        System.out.println("Total before discount: " + cart.getTotalPrice());
        cart.applyDiscount(0.1);
        System.out.println("Total after discount: " + cart.getTotalPrice());

        cart.checkout();
        System.out.println("Total after checkout: " + cart.getTotalPrice());
    }

    private static void runStudentManagerDemo() {
        System.out.println();
        System.out.println("===== StudentManager =====");

        StudentManager manager = new StudentManager();
        manager.addStudent(1, "Nguyen Van A", 3.5);
        manager.addStudent(2, "Tran Thi B", 4.0);

        System.out.println("Student 1: " + manager.getStudent(1));
        System.out.println("Average GPA: " + manager.getAverageGpa());
        System.out.println("Is honor student: " + manager.isHonorStudent(1));

        manager.updateGpa(1, 3.8);
        System.out.println("Student 1 after update GPA: " + manager.getStudent(1));
    }
}
