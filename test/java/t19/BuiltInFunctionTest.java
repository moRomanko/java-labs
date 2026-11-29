package t19;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.function.Function;

import static org.junit.jupiter.api.Assertions.*;

class BuiltInFunctionTest {

    private Function<Integer, String> function;

    @BeforeEach
    void setUp() {

        function = Ternary.builtInFunction();
    }

    @Test
    void shouldReturnPositiveForPositiveNumber() {

        assertEquals("Positive", function.apply(10));
    }

    @Test
    void shouldReturnPositiveForZero() {

        assertEquals("Positive", function.apply(0));
    }

    @Test
    void shouldReturnNegativeForNegativeNumber() {

        assertEquals("Negative", function.apply(-10));
    }

    @Test
    void shouldHandleMaxInteger() {

        assertEquals("Positive", function.apply(Integer.MAX_VALUE));
    }

    @Test
    void shouldHandleMinInteger() {

        assertEquals("Negative", function.apply(Integer.MIN_VALUE));
    }

    @Test
    void factoryShouldCreateFunction() {

        assertNotNull(function);
    }
}