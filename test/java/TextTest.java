import entity.*;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class TextTest {

    @Test
    void shouldAddParagraph() {

        Text text = new Text();

        Paragraph paragraph = new Paragraph();

        text.addParagraph(paragraph);

        assertEquals(1, text.getParagraphs().size());
    }
}