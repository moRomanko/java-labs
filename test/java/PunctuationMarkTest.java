import entity.PunctuationMark;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class PunctuationMarkTest {
    @Test
    void constructorShouldStoreSymbol() {

        PunctuationMark mark = new PunctuationMark("!");

        assertEquals("!", mark.getValue());
    }
}