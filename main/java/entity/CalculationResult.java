package entity;

import java.math.BigDecimal;

public class CalculationResult {

    private final BigDecimal sum;
    private final BigDecimal average;
    private final int count;

    public CalculationResult(BigDecimal sum, BigDecimal average, int count) {

        this.sum = sum;
        this.average = average;
        this.count = count;
    }

    public BigDecimal getSum() {
        return sum;
    }

    public BigDecimal getAverage() {
        return average;
    }

    public int getCount() {
        return count;
    }

    @Override
    public String toString() {
        return "CalculationResult{" +
                "sum=" + sum +
                ", average=" + average +
                ", count=" + count +
                '}';
    }
}