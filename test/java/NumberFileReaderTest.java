import exception.InvalidNumberException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import reader.NumberFileReader;

import java.io.IOException;
import java.math.BigDecimal;
import java.net.URISyntaxException;
import java.nio.file.Path;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class NumberFileReaderTest {

    private NumberFileReader reader;

    @BeforeEach
    void setUp() {
        reader = new NumberFileReader();
    }

    private String getFilePath(String fileName)
            throws URISyntaxException {

        return Path.of(getClass().getClassLoader().getResource("data/" + fileName).toURI()).toString();
    }

    @Test
    void shouldReadValidNumbers()
            throws Exception {

        List<BigDecimal> numbers = reader.read(getFilePath("valid_numbers.txt"));

        assertEquals(5, numbers.size());
        assertEquals(0, new BigDecimal("12.5").compareTo(numbers.get(0)));
        assertEquals(0, new BigDecimal("10.5").compareTo(numbers.get(1)));
        assertEquals(0, new BigDecimal("25.75").compareTo(numbers.get(2)));
    }

    @Test
    void shouldThrowExceptionForInvalidNumber()
            throws Exception {

        assertThrows(InvalidNumberException.class, () -> reader.read(getFilePath("invalid_number.txt")));
    }

    @Test
    void shouldThrowExceptionForInvalidLocale()
            throws Exception {

        assertThrows(InvalidNumberException.class, () -> reader.read(getFilePath("invalid_locale.txt")));
    }

    @Test
    void shouldThrowExceptionForOverflow()
            throws Exception {

        assertThrows(InvalidNumberException.class, () -> reader.read(getFilePath("overflow.txt")));
    }

    @Test
    void shouldThrowExceptionForMissingRecord()
            throws Exception {

        assertThrows(InvalidNumberException.class, () -> reader.read(getFilePath("missing_record.txt")));
    }

    @Test
    void shouldThrowExceptionForInvalidCount()
            throws Exception {

        assertThrows(InvalidNumberException.class, () -> reader.read(getFilePath("invalid_count.txt")));
    }

    @Test
    void shouldThrowIOExceptionWhenFileDoesNotExist() {

        assertThrows(IOException.class, () -> reader.read("nonexistent_numbers_file.txt"));
    }
}