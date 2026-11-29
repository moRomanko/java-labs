package t9;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class SymbolCounterTest {

    private SymbolCounter counter;

    @BeforeEach
    void setUp() {

        counter = (text, symbol) -> text.chars()
                        .filter(ch -> ch == symbol)
                        .count();
    }

    @Test
    void shouldCountSymbolOccurrences() {

        assertEquals(3, counter.count("banana", 'a'));
    }

    @Test
    void shouldReturnZeroIfSymbolAbsent() {

        assertEquals(0, counter.count("banana", 'x'));
    }

    @Test
    void shouldCountSpaces() {

        assertEquals(3, counter.count("a b c d", ' '));
    }

    @Test
    void shouldWorkWithEmptyString() {

        assertEquals(0, counter.count("", 'a'));
    }
}