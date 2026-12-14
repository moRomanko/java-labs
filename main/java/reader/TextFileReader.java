package reader;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class TextFileReader {

    public String read(String path)
            throws IOException {

        String text = Files.readString(Path.of(path));

        return text.replaceAll("\\s+", " ");
    }
}