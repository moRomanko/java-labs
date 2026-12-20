package service;

import entity.CalculationResult;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.math.BigDecimal;
import java.math.MathContext;
import java.util.List;

public class NumberService {

    private static final Logger logger = LogManager.getLogger(NumberService.class);

    public CalculationResult calculate(List<BigDecimal> numbers) {

        if (numbers == null || numbers.isEmpty()) {

            logger.error("Список чисел пуст");
            throw new IllegalArgumentException("Список чисел не должен быть пустым");
        }

        BigDecimal sum = BigDecimal.ZERO;

        for (BigDecimal number : numbers) {
            sum = sum.add(number);
        }

        BigDecimal average = sum.divide(BigDecimal.valueOf(numbers.size()), MathContext.DECIMAL128);

        logger.info("Сумма чисел: {}", sum);
        logger.info("Среднее значение: {}", average);

        return new CalculationResult(sum, average, numbers.size());
    }
}