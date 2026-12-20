import entity.CalculationResult;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

class CalculationResultTest {

    @Test
    void constructorShouldInitializeFields() {

        CalculationResult result = new CalculationResult(new BigDecimal("100"), new BigDecimal("25"),4);

        assertEquals(new BigDecimal("100"), result.getSum());
        assertEquals(new BigDecimal("25"), result.getAverage());
        assertEquals(4, result.getCount());
    }

    @Test
    void toStringShouldContainValues() {

        CalculationResult result = new CalculationResult(new BigDecimal("100"), new BigDecimal("25"), 4);

        String text = result.toString();

        assertTrue(text.contains("100"));
        assertTrue(text.contains("25"));
        assertTrue(text.contains("4"));
    }
}