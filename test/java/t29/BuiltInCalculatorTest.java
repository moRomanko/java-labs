package t29;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.function.ToIntFunction;

import static org.junit.jupiter.api.Assertions.*;

class BuiltInCalculatorTest {

    private ToIntFunction<int[]> calculator;

    @BeforeEach
    void setUp() {

        calculator =
                TreeTask.builtInCalculator();
    }

    @Test
    void shouldCalculateDepthFour() {

        int[] numbers = {8, 3, 10, 1, 6, 14, 4, 7, 13};

        assertEquals(4, calculator.applyAsInt(numbers));
    }

    @Test
    void shouldReturnOneForSingleNode() {

        int[] numbers = {5};

        assertEquals(1, calculator.applyAsInt(numbers));
    }

    @Test
    void shouldReturnZeroForEmptyArray() {

        int[] numbers = {};

        assertEquals(0, calculator.applyAsInt(numbers));
    }

    @Test
    void shouldHandleDegenerateTree() {

        int[] numbers = {1, 2, 3, 4, 5};

        assertEquals(5, calculator.applyAsInt(numbers));
    }

    @Test
    void factoryShouldCreateCalculator() {

        assertNotNull(calculator);
    }
}