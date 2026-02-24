package com.nomelestar;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CalculatorTest {

    private final Calculator calc = new Calculator();

    @Test
    void add_ok() {
        assertEquals(7, calc.add(3, 4));
    }

    @Test
    void subtract_ok() {
        assertEquals(1, calc.subtract(5, 4));
    }

    @Test
    void multiply_ok() {
        assertEquals(12, calc.multiply(3, 4));
    }

    @Test
    void divide_ok() {
        assertEquals(2, calc.divide(10, 5));
    }

    @Test
    void divide_byZero_throws() {
        assertThrows(IllegalArgumentException.class, () -> calc.divide(10, 0));
    }
    @Test
    void expo() {
        assertEquals(2.0, calc.expo(2, 1));
    }
}