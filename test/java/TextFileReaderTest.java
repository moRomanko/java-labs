import org.junit.jupiter.api.Test;
import reader.TextFileReader;

import java.io.File;
import java.io.FileWriter;

import static org.junit.jupiter.api.Assertions.*;

class TextFileReaderTest {

    @Test
    void shouldReadFileAndNormalizeSpaces()
            throws Exception {

        File temp = File.createTempFile("text", ".txt");

        try (FileWriter writer = new FileWriter(temp)) {

            writer.write("Java     is\t\tgreat");
        }

        TextFileReader reader = new TextFileReader();

        String text = reader.read(temp.getAbsolutePath());

        assertEquals("Java is great", text);
    }
}