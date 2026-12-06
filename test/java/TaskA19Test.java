import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import A19.TextTransformer;

import static org.junit.jupiter.api.Assertions.*;

class TaskA19Test {

    private TextTransformer transformer;

    @BeforeEach
    void setUp() {
        transformer = new TextTransformer();
    }

    @Test
    void shouldCapitalizeRussianWordsUsingString() {
        String text = "мама мыла раму";

        String result =
                transformer.capitalizeWordsWithString(text);

        assertEquals("Мама Мыла Раму", result);
    }

    @Test
    void shouldCapitalizeRussianWordsUsingStream() {
        String text = "мама мыла раму";

        String result =
                transformer.capitalizeWordsWithStream(text);

        assertEquals("Мама Мыла Раму", result);
    }

    @Test
    void shouldCapitalizeEnglishWords() {
        String text = "java stream api";

        String result =
                transformer.capitalizeWordsWithStream(text);

        assertEquals("Java Stream Api", result);
    }

    @Test
    void shouldIgnoreWordsContainingDigits() {
        String text = "java test123 stream";

        String result =
                transformer.capitalizeWordsWithString(text);

        assertEquals("Java test123 Stream", result);
    }

    @Test
    void shouldIgnoreWordsContainingHyphen() {
        String text = "hello-world java";

        String result =
                transformer.capitalizeWordsWithStream(text);

        assertEquals("hello-world Java", result);
    }

    @Test
    void shouldIgnoreSpecialCharacters() {
        String text = "user@mail.com java c++";

        String result =
                transformer.capitalizeWordsWithString(text);

        assertEquals("user@mail.com Java c++", result);
    }

    @Test
    void shouldLeaveAlreadyCapitalizedWords() {
        String text = "Java Spring Boot";

        String result =
                transformer.capitalizeWordsWithStream(text);

        assertEquals("Java Spring Boot", result);
    }

    @Test
    void shouldHandleSingleWord() {
        String text = "программирование";

        String result =
                transformer.capitalizeWordsWithString(text);

        assertEquals("Программирование", result);
    }

    @Test
    void shouldHandleEmptyString() {
        String result =
                transformer.capitalizeWordsWithString("");

        assertEquals("", result);
    }

    @Test
    void shouldHandleNull() {
        String result =
                transformer.capitalizeWordsWithStream(null);

        assertNull(result);
    }

    @Test
    void bothImplementationsShouldReturnSameResult() {
        String text =
                "java test123 hello-world spring boot c++ мама";

        String stringResult =
                transformer.capitalizeWordsWithString(text);

        String streamResult =
                transformer.capitalizeWordsWithStream(text);

        assertEquals(stringResult, streamResult);
    }

    @Test
    void shouldCapitalizeOnlyPureAlphabeticWords() {
        String text = "java c++ spring-boot test123 мама";

        String result =
                transformer.capitalizeWordsWithStream(text);

        assertEquals(
                "Java c++ spring-boot test123 Мама",
                result
        );
    }
}