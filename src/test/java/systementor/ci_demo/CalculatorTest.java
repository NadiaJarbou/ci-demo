package systementor.ci_demo;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;

import static org.junit.jupiter.api.Assertions.*;

class CalculatorTest {

    Calculator calc;

    @BeforeEach
    void setUp() {
        calc = new Calculator();
    }

    @Test
    void add() {

        int result = calc.add(1, 3);
        assertEquals(4, result);
    }

    @Test
    void subtract() {

        int result = calc.subtract(10, 7);
        assertEquals(3, result);
    }

    @Test
    void multiply() {

        int result = calc.multiply(2, 5);
        assertEquals(10, result);
    }

    @Test
    void divide() {

        int result = calc.divide(10, 2);
        assertEquals(5, result);
    }

    @Test
    void AddNegativeNumber() {

        int result = calc.add(-10, 5);
        assertEquals(-5, result);
    }

    @Test
    void square() {

        int result = calc.square(5);
        assertEquals(25, result);
    }

    @Test
    void squareNegativeNumber() {

        int result = calc.square(-5);
        assertEquals(25, result);
    }

    @Test
    void divideByZero() {

        assertThrows(ArithmeticException.class, () -> {
            calc.divide(10, 0);
        });
    }
}