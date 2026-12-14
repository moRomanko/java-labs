import entity.Word;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class WordTest {

    @Test
    void constructorShouldStoreValue() {

        Word word = new Word("Java");

        assertEquals("Java", word.getValue());
    }
}