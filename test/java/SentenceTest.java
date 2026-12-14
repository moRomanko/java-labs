import entity.*;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class SentenceTest {

    @Test
    void shouldAddLexeme() {

        Sentence sentence = new Sentence();

        sentence.addLexeme(new Word("Java"));

        assertEquals(1, sentence.getLexemes().size());
    }

    @Test
    void shouldStoreLexemesInOrder() {

        Sentence sentence = new Sentence();

        sentence.addLexeme(new Word("Hello"));

        sentence.addLexeme(new PunctuationMark("!"));

        assertEquals("Hello", sentence.getLexemes().get(0).getValue());

        assertEquals("!", sentence.getLexemes().get(1).getValue());
    }
}