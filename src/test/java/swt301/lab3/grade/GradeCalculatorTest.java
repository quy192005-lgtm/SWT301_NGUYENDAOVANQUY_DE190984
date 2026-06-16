package swt301.lab3.grade;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class GradeCalculatorTest {

    @Test
    void calculateAverageShouldReturnCorrectValue() {
        GradeCalculator calculator = new GradeCalculator();

        int[] scores = {80, 90, 100};

        double result = calculator.calculateAverage(scores);

        assertEquals(90.0, result);
    }

    @Test
    void calculateAverageShouldReturnDecimalValue() {
        GradeCalculator calculator = new GradeCalculator();

        int[] scores = {80, 81};

        double result = calculator.calculateAverage(scores);

        assertEquals(80.5, result);
    }

    @Test
    void calculateAverageShouldThrowExceptionWhenScoresIsNull() {
        GradeCalculator calculator = new GradeCalculator();

        assertThrows(IllegalArgumentException.class, () -> calculator.calculateAverage(null));
    }

    @Test
    void calculateAverageShouldThrowExceptionWhenScoresIsEmpty() {
        GradeCalculator calculator = new GradeCalculator();

        int[] scores = {};

        assertThrows(IllegalArgumentException.class, () -> calculator.calculateAverage(scores));
    }

    @Test
    void calculateAverageShouldThrowExceptionWhenScoreIsInvalid() {
        GradeCalculator calculator = new GradeCalculator();

        int[] scores = {80, 120};

        assertThrows(IllegalArgumentException.class, () -> calculator.calculateAverage(scores));
    }

    @Test
    void classifyShouldReturnExcellent() {
        GradeCalculator calculator = new GradeCalculator();

        assertEquals("Excellent", calculator.classify(95));
    }

    @Test
    void classifyShouldReturnGood() {
        GradeCalculator calculator = new GradeCalculator();

        assertEquals("Good", calculator.classify(75));
    }

    @Test
    void classifyShouldReturnPass() {
        GradeCalculator calculator = new GradeCalculator();

        assertEquals("Pass", calculator.classify(55));
    }

    @Test
    void classifyShouldReturnFail() {
        GradeCalculator calculator = new GradeCalculator();

        assertEquals("Fail", calculator.classify(40));
    }

    @Test
    void classifyShouldThrowExceptionWhenAverageIsNotFinite() {
        GradeCalculator calculator = new GradeCalculator();

        assertThrows(IllegalArgumentException.class, () -> calculator.classify(Double.NaN));
    }
}
