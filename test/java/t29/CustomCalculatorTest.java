package t29;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CustomCalculatorTest {

    private TreeDepthCalculator calculator;

    @BeforeEach
    void setUp() {

        calculator = TreeTask.customCalculator();
    }

    @Test
    void shouldCalculateDepthFour() {

        int[] numbers = {8, 3, 10, 1, 6, 14, 4, 7, 13};

        assertEquals(4, calculator.calculate(numbers));
    }

    @Test
    void shouldReturnOneForSingleNode() {

        int[] numbers = {5};

        assertEquals(1, calculator.calculate(numbers));
    }

    @Test
    void shouldReturnZeroForEmptyArray() {

        int[] numbers = {};

        assertEquals(0, calculator.calculate(numbers));
    }

    @Test
    void shouldHandleDegenerateTree() {

        int[] numbers = {1, 2, 3, 4, 5};

        assertEquals(5, calculator.calculate(numbers));
    }

    @Test
    void factoryShouldCreateCalculator() {

        assertNotNull(calculator);
    }
}