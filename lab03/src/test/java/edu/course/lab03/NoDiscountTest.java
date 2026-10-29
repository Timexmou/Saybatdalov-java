package edu.course.lab03;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class NoDiscountTest {
    @Test
    void returnsOriginalPrice() {
        assertEquals(100.0, new NoDiscount().apply(100.0), 1e-9);
    }

    @Test
    void rejectsNegativePrice() {
        assertThrows(IllegalArgumentException.class, () -> new NoDiscount().apply(-1));
    }
}
