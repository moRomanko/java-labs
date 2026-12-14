package writer;

import entity.Word;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class TextFileWriter {

    public void write(
            String path,
            List<Word> words)
            throws IOException {

        String result =
                words.stream()
                        .map(Word::getValue)
                        .reduce(
                                "",
                                (a, b) ->
                                        a + " " + b);

        Files.writeString(
                Path.of(path),
                result.trim());
    }
}