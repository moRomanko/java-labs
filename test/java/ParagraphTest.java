import entity.*;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class ParagraphTest {

    @Test
    void shouldAddSentence() {

        Paragraph paragraph = new Paragraph();

        Sentence sentence = new Sentence();

        paragraph.addSentence(sentence);

        assertEquals(1, paragraph.getSentences().size());
    }
}