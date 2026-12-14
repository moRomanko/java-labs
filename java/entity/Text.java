package entity;

import java.util.ArrayList;
import java.util.List;

public class Text {

    private List<Paragraph> paragraphs =
            new ArrayList<>();

    public void addParagraph(
            Paragraph paragraph) {

        paragraphs.add(paragraph);
    }

    public List<Paragraph> getParagraphs() {
        return paragraphs;
    }
}