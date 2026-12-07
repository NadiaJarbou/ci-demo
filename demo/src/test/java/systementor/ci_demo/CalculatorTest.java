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
    @Test
    void subtract() {
        Calculator calc = new Calculator();
        int result = calc.subtract(10, 7);
        assertEquals(3, result);
    }
    @Test
    void multiply() {
        Calculator calc = new Calculator();
        int result = calc.multiply(2, 5);
        assertEquals( 10, result);
    }
    @Test
    void divide(){
        Calculator calc = new Calculator();
        int result = calc.divide(10, 2);
        assertEquals(5, result);
    }
    @Test
    void AddNegativeNumber(){
    Calculator calc = new Calculator();
    int result = calc.add(-10, 5);
    assertEquals(-5, result);
    }
}