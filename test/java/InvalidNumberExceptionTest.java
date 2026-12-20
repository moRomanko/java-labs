import exception.InvalidNumberException;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class InvalidNumberExceptionTest {

    @Test
    void shouldStoreExceptionMessage() {

        InvalidNumberException exception = new InvalidNumberException("Некорректное число");

        assertEquals("Некорректное число", exception.getMessage());
    }

    @Test
    void shouldStoreExceptionCause() {

        NumberFormatException cause = new NumberFormatException("abc");
        InvalidNumberException exception = new InvalidNumberException("Ошибка преобразования", cause);

        assertEquals("Ошибка преобразования", exception.getMessage());
        assertSame(cause, exception.getCause());
    }
}