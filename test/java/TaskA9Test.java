import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import A9.WordCounter;

import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

class TaskA9Test {

    private WordCounter counter;

    @BeforeEach
    void setUp() {
        counter = new WordCounter();
    }

    @Test
    void shouldCountWordsCorrectlyUsingString() {
        String text = "Мама мыла раму. Мама мыла окно.";

        Map<String, Integer> result =
                counter.countWordsWithString(text);

        assertEquals(2, result.get("мама"));
        assertEquals(2, result.get("мыла"));
        assertEquals(1, result.get("раму"));
        assertEquals(1, result.get("окно"));
    }

    @Test
    void shouldCountWordsCorrectlyUsingStream() {
        String text = "Мама мыла раму. Мама мыла окно.";

        Map<String, Integer> result =
                counter.countWordsWithStream(text);

        assertEquals(2, result.get("мама"));
        assertEquals(2, result.get("мыла"));
        assertEquals(1, result.get("раму"));
        assertEquals(1, result.get("окно"));
    }

    @Test
    void shouldIgnoreCase() {
        String text = "Java JAVA java JaVa";

        Map<String, Integer> result =
                counter.countWordsWithStream(text);

        assertEquals(4, result.get("java"));
        assertEquals(1, result.size());
    }

    @Test
    void shouldIgnorePunctuation() {
        String text = "Привет! Привет? Привет, Привет.";

        Map<String, Integer> result =
                counter.countWordsWithString(text);

        assertEquals(4, result.get("привет"));
    }

    @Test
    void shouldHandleMultipleSpaces() {
        String text = "one    two\t\tthree\none";

        Map<String, Integer> result =
                counter.countWordsWithStream(text);

        assertEquals(2, result.get("one"));
        assertEquals(1, result.get("two"));
        assertEquals(1, result.get("three"));
    }

    @Test
    void shouldReturnEmptyMapForEmptyString() {
        Map<String, Integer> result =
                counter.countWordsWithString("");

        assertTrue(result.isEmpty());
    }

    @Test
    void shouldReturnEmptyMapForBlankString() {
        Map<String, Integer> result =
                counter.countWordsWithStream("      ");

        assertTrue(result.isEmpty());
    }

    @Test
    void shouldReturnEmptyMapForNull() {
        Map<String, Integer> result =
                counter.countWordsWithString(null);

        assertTrue(result.isEmpty());
    }

    @Test
    void bothImplementationsShouldReturnSameResult() {
        String text = """
                Java Java Python.
                Python, C++ Java!
                Kotlin Python Java.
                """;

        Map<String, Integer> stringResult =
                counter.countWordsWithString(text);

        Map<String, Integer> streamResult =
                counter.countWordsWithStream(text);

        assertEquals(stringResult, streamResult);
    }

    @Test
    void shouldCountNumbersAsWords() {
        String text = "123 123 456 123";

        Map<String, Integer> result =
                counter.countWordsWithStream(text);

        assertEquals(3, result.get("123"));
        assertEquals(1, result.get("456"));
    }
}