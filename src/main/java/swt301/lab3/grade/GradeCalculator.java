package swt301.lab3.grade;

public class GradeCalculator {

    public double calculateAverage(int[] scores) {
        if (scores == null) {
            throw new IllegalArgumentException("Scores must not be null");
        }

        if (scores.length == 0) {
            throw new IllegalArgumentException("Scores must not be empty");
        }

        long total = 0;

        for (int i = 0; i < scores.length; i++) {
            if (scores[i] < 0 || scores[i] > 100) {
                throw new IllegalArgumentException("Score must be between 0 and 100");
            }

            total += scores[i];
        }

        return (double) total / scores.length;
    }

    public String classify(double average) {
        if (!Double.isFinite(average) || average < 0 || average > 100) {
            throw new IllegalArgumentException("Average must be between 0 and 100");
        }

        if (average >= 90) {
            return "Excellent";
        }

        if (average >= 70) {
            return "Good";
        }

        if (average >= 50) {
            return "Pass";
        }

        return "Fail";
    }

    public void printResult(int[] scores) {
        double average = calculateAverage(scores);

        System.out.println("Average: " + average);
        System.out.println("Grade: " + classify(average));
    }
}
