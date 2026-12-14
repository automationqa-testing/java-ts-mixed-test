package com.example;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import static org.junit.jupiter.api.Assertions.*;

class CalculatorTest {

    private Calculator calculator;

    @BeforeEach
    void setUp() {
        calculator = new Calculator();
    }

    @Test
    void testAdd() {
        assertEquals(5, calculator.add(2, 3));
        assertEquals(-1, calculator.add(-2, 1));
        assertEquals(0, calculator.add(0, 0));
    }

    @Test
    void testSubtract() {
        assertEquals(2, calculator.subtract(5, 3));
        assertEquals(-3, calculator.subtract(2, 5));
    }

    @Test
    void testMultiply() {
        assertEquals(12, calculator.multiply(4, 3));
        assertEquals(0, calculator.multiply(5, 0));
        assertEquals(-6, calculator.multiply(-2, 3));
    }

    @Test
    void testDivide() {
        assertEquals(5.0, calculator.divide(10, 2));
        assertEquals(2.5, calculator.divide(5, 2));
    }

    @Test
    void testDivideByZero() {
        assertThrows(ArithmeticException.class, () -> calculator.divide(5, 0));
    }

    @Test
    void testIsEven() {
        assertTrue(calculator.isEven(4));
        assertFalse(calculator.isEven(3));
        assertTrue(calculator.isEven(0));
    }

    @Test
    void testMax() {
        assertEquals(5, calculator.max(3, 5));
        assertEquals(5, calculator.max(5, 3));
    }

    @Test
    void testMin() {
        assertEquals(3, calculator.min(3, 5));
        assertEquals(3, calculator.min(5, 3));
    }
}
