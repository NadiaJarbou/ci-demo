package systementor.ci_demo;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CalculatorTest {

    @Test
    void add() {
        Calculator calc = new Calculator();
        int result = calc.add(1, 3);
        assertEquals(4, result);
    }
}