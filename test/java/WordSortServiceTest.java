import entity.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import service.WordSortService;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class WordSortServiceTest {

    private WordSortService service;

    @BeforeEach
    void setUp() {

        service = new WordSortService();
    }

    @Test
    void shouldExtractWords() {

        List<Word> words = service.extractWords("Java, Spring! Hibernate.");

        assertEquals(3, words.size());

        assertEquals("Java", words.get(0).getValue());

        assertEquals("Spring", words.get(1).getValue());

        assertEquals("Hibernate", words.get(2).getValue());
    }

    @Test
    void shouldParseEmptyText() {

        List<Word> words = service.extractWords("");

        assertTrue(words.isEmpty());
    }

    @Test
    void shouldSortByLetterCount() {

        String text = "Banana Java is";

        List<Word> result = service.sortByLetterCount(text, 'a');

        assertEquals("is", result.get(0).getValue());

        assertEquals("Java", result.get(1).getValue());

        assertEquals("Banana", result.get(2).getValue());
    }

    @Test
    void shouldSortAlphabeticallyWhenCountsEqual() {

        String text = "cat bat hat";

        List<Word> result = service.sortByLetterCount(text, 'a');

        assertEquals("bat", result.get(0).getValue());

        assertEquals("cat", result.get(1).getValue());

        assertEquals("hat", result.get(2).getValue());
    }

    @Test
    void shouldHandleMissingLetter() {

        String text = "Java Spring";

        List<Word> result = service.sortByLetterCount(text, 'z');

        assertEquals(2, result.size());
    }

}