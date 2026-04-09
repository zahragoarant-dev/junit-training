package com.zahra.junit_training;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class CalculatorTest {

    @Test
    void shouldAddTwoNumbers() {
        Calculator calculator = new Calculator();

        int result = calculator.add(2,3);
        assertEquals(5, result);
    }

    @Test
    void shouldSubstractTwoNumbers() {
        // Arange
        Calculator calculator = new Calculator();

        // Act
        int result = calculator.subtract(5, 2);

        // Assert
        assertEquals(3, result);
    }

}
