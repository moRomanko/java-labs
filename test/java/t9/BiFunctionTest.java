package t9;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.function.BiFunction;
import static org.junit.jupiter.api.Assertions.*;

class BiFunctionTest {

    private BiFunction<String, Character, Long> counter;

    @BeforeEach
    void setUp() {

        counter = (text, symbol) -> text.chars()
                        .filter(ch -> ch == symbol)
                        .count();
    }

    @Test
    void shouldCountOccurrences() {

        assertEquals(3, counter.apply("banana", 'a'));
    }

    @Test
    void shouldReturnZeroForMissingSymbol() {

        assertEquals(0, counter.apply("banana", 'x'));
    }

    @Test
    void shouldCountSpaces() {

        assertEquals(3, counter.apply("a b c d", ' '));
    }

    @Test
    void shouldWorkWithEmptyString() {

        assertEquals(0, counter.apply("", 'a'));
    }
}