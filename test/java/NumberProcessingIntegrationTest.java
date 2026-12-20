import entity.CalculationResult;
import org.junit.jupiter.api.Test;
import reader.NumberFileReader;
import service.NumberService;

import java.math.BigDecimal;
import java.nio.file.Path;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class NumberProcessingIntegrationTest {

    @Test
    void shouldReadFileAndCalculateResult()
            throws Exception {

        Path path = Path.of(getClass().getClassLoader().getResource("data/valid_numbers.txt").toURI());

        NumberFileReader reader = new NumberFileReader();

        NumberService service = new NumberService();

        List<BigDecimal> numbers = reader.read(path.toString());

        CalculationResult result = service.calculate(numbers);

        assertEquals(0, new BigDecimal("199.5").compareTo(result.getSum()));
        assertEquals(0, new BigDecimal("39.9").compareTo(result.getAverage()));
        assertEquals(5, result.getCount());
    }
}