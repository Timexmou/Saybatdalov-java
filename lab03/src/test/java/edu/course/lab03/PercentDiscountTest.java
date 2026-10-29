package edu.course.lab03;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class PercentDiscountTest {
    @Test
    void twentyPercentOfHundredIsEighty() {
        assertEquals(80.0, new PercentDiscount(20).apply(100.0), 1e-9);
    }

    @Test
    void rejectsPercentOutOfRange() {
        assertThrows(IllegalArgumentException.class, () -> new PercentDiscount(-1));
        assertThrows(IllegalArgumentException.class, () -> new PercentDiscount(100.1));
    }

    @Test
    void rejectsNegativePrice() {
        assertThrows(IllegalArgumentException.class, () -> new PercentDiscount(10).apply(-5));
    }
}
