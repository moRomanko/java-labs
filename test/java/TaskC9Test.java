import C9.TextFormatter;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class TaskC9Test {

    private TextFormatter formatter;

    @BeforeEach
    void setUp() {
        formatter = new TextFormatter();
    }

    @Test
    void shouldFormatTextUsingString() {

        String text = "Мама мыла раму и окно";

        String expected =
                """
                        Мама мыла
                        раму и
                        окно""";

        String actual =
                formatter.formatWithString(text, 10);

        assertEquals(expected, actual);
    }

    @Test
    void shouldFormatTextUsingStream() {

        String text = "Мама мыла раму и окно";

        String expected =
                """
                        Мама мыла
                        раму и
                        окно""";

        String actual =
                formatter.formatWithStream(text, 10);

        assertEquals(expected, actual);
    }

    @Test
    void shouldKeepTextInOneLine() {

        String text = "Java Stream API";

        String result =
                formatter.formatWithString(text, 100);

        assertEquals("Java Stream API", result);
    }

    @Test
    void shouldMoveLongWordToNextLine() {

        String text = "Java Spring programming";

        String expected =
                """
                        Java
                        Spring
                        programming""";

        String actual =
                formatter.formatWithString(text, 8);

        assertEquals(expected, actual);
    }

    @Test
    void shouldNormalizeMultipleSpaces() {

        String text =
                "Java     Stream      API";

        String expected =
                """
                        Java
                        Stream
                        API""";

        String actual =
                formatter.formatWithString(text, 6);

        assertEquals(expected, actual);
    }

    @Test
    void shouldNormalizeTabsAndNewLines() {

        String text =
                "Java\t\tStream\n\nAPI";

        String expected =
                """
                        Java
                        Stream
                        API""";

        String actual =
                formatter.formatWithString(text, 6);

        assertEquals(expected, actual);
    }

    @Test
    void shouldHandleSingleWord() {

        String result =
                formatter.formatWithString(
                        "Programming",
                        20
                );

        assertEquals("Programming", result);
    }

    @Test
    void shouldHandleEmptyString() {

        String result =
                formatter.formatWithString("", 10);

        assertEquals("", result);
    }

    @Test
    void shouldHandleBlankString() {

        String result =
                formatter.formatWithStream("     ", 10);

        assertEquals("", result);
    }

    @Test
    void shouldHandleNull() {

        String result =
                formatter.formatWithString(null, 10);

        assertEquals("", result);
    }

    @Test
    void eachLineShouldNotExceedLimit() {

        String text =
                "Java Stream API provides functional style operations";

        String result =
                formatter.formatWithString(text, 15);

        String[] lines = result.split("\\R");

        for (String line : lines) {
            assertTrue(line.length() <= 15);
        }
    }

    @Test
    void bothImplementationsShouldProduceSameResult() {

        String text =
                "Java Stream API provides functional style operations";

        String stringResult =
                formatter.formatWithString(text, 15);

        String streamResult =
                formatter.formatWithStream(text, 15);

        assertEquals(stringResult, streamResult);
    }
}