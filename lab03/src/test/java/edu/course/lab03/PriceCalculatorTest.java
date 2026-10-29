package edu.course.lab03;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class PriceCalculatorTest {
    @Test
    void policyCanBeReplacedWithoutChangingCalculator() {
        PriceCalculator plain = new PriceCalculator(new NoDiscount());
        PriceCalculator discounted = new PriceCalculator(new PercentDiscount(20));

        assertEquals(100.0, plain.finalPrice(100.0), 1e-9);
        assertEquals(80.0, discounted.finalPrice(100.0), 1e-9);
    }
}
