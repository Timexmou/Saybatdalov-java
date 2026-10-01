package edu.course.lab01;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CourseToolkitTest {

    @Test
    void returnsTrueForEvenNumber() {
        boolean result = CourseToolkit.isEven(8);

        assertTrue(result);
    }

    @Test
    void returnsFalseForOddNumber() {
        boolean result = CourseToolkit.isEven(7);

        assertFalse(result);
    }

    @Test
    void returnsTrueForNegativeEvenNumber() {
        boolean result = CourseToolkit.isEven(-8);

        assertTrue(result);
    }

    // isPrime

    @Test
    void returnsTrueForTwo() {
        boolean result = CourseToolkit.isPrime(2);

        assertTrue(result);
    }

    @Test
    void returnsTrueForSmallPrime() {
        boolean result = CourseToolkit.isPrime(13);

        assertTrue(result);
    }

    @Test
    void returnsFalseForCompositeNumber() {
        boolean result = CourseToolkit.isPrime(15);

        assertFalse(result);
    }

    @Test
    void returnsTrueForLargePrime() {
        boolean result = CourseToolkit.isPrime(97);

        assertTrue(result);
    }

    // isPalindrome

    @Test
    void returnsTrueForSimplePalindrome() {
        boolean result = CourseToolkit.isPalindrome("level");

        assertTrue(result);
    }

    @Test
    void returnsFalseForNonPalindrome() {
        boolean result = CourseToolkit.isPalindrome("java");

        assertFalse(result);
    }

    @Test
    void isCaseSensitive() {
        boolean result = CourseToolkit.isPalindrome("Level");

        assertFalse(result);
    }

    // average

    @Test
    void computesAverageForPositiveValues() {
        int[] values = {1, 2, 3, 4};
        double result = CourseToolkit.average(values);
        assertEquals(2.5, result, 1e-9);
    }

    @Test
    void computesAverageForNegativeValues() {
        int[] values = {-1, -2, -3};
        double result = CourseToolkit.average(values);
        assertEquals(-2.0, result, 1e-9);
    }

    @Test
    void computesAverageForSingleElement() {
        int[] values = {7};
        double result = CourseToolkit.average(values);
        assertEquals(7.0, result, 1e-9);
    }

    // Дополнительное задание: Реализация min и max для массива

    @Test
    void returnsMinForPositiveValues() {
        int[] values = {4, 8, 15, 16, 23, 42};
        assertEquals(4, CourseToolkit.min(values));
    }

    @Test
    void returnsMaxForPositiveValues() {
        int[] values = {4, 8, 15, 16, 23, 42};
        assertEquals(42, CourseToolkit.max(values));
    }
}
