import entity.CalculationResult;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import service.NumberService;

import java.math.BigDecimal;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class NumberServiceTest {

    private NumberService service;

    @BeforeEach
    void setUp() {
        service = new NumberService();
    }

    @Test
    void shouldCalculateSumAndAverage() {

        List<BigDecimal> numbers = List.of(new BigDecimal("10.5"), new BigDecimal("20.5"), new BigDecimal("30"));
        CalculationResult result = service.calculate(numbers);

        assertEquals(0, new BigDecimal("61").compareTo(result.getSum()));
        assertEquals(0, new BigDecimal("20.33333333333333333333333333333333").compareTo(result.getAverage()));
        assertEquals(3, result.getCount());
    }

    @Test
    void shouldCalculateWithNegativeNumbers() {

        List<BigDecimal> numbers = List.of(new BigDecimal("-10"), new BigDecimal("20"));
        CalculationResult result = service.calculate(numbers);

        assertEquals(0, new BigDecimal("10").compareTo(result.getSum()));
        assertEquals(0, new BigDecimal("5").compareTo(result.getAverage()));
    }

    @Test
    void shouldCalculateSingleNumber() {

        List<BigDecimal> numbers = List.of(new BigDecimal("15.5"));
        CalculationResult result = service.calculate(numbers);

        assertEquals(0, new BigDecimal("15.5").compareTo(result.getSum()));
        assertEquals(0, new BigDecimal("15.5").compareTo(result.getAverage()));
        assertEquals(1, result.getCount());
    }

    @Test
    void shouldThrowExceptionForEmptyList() {

        assertThrows(IllegalArgumentException.class, () -> service.calculate(List.of()));
    }

    @Test
    void shouldThrowExceptionForNullList() {

        assertThrows(IllegalArgumentException.class, () -> service.calculate(null));
    }

    @Test
    void shouldReturnCorrectCount() {

        CalculationResult result = service.calculate(List.of(BigDecimal.ONE, BigDecimal.TEN, BigDecimal.ZERO));

        assertEquals(3, result.getCount());
    }
}