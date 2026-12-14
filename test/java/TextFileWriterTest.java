import entity.*;
import org.junit.jupiter.api.Test;
import writer.TextFileWriter;

import java.io.File;
import java.nio.file.Files;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class TextFileWriterTest {

    @Test
    void shouldWriteWordsToFile()
            throws Exception {

        File temp = File.createTempFile("result", ".txt");

        List<Word> words = List.of(new Word("Java"), new Word("Spring")         );

        TextFileWriter writer = new TextFileWriter();

        writer.write(temp.getAbsolutePath(), words);

        String content = Files.readString(temp.toPath());

        assertEquals("Java Spring", content);
    }
}