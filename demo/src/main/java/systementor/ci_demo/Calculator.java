package systementor.ci_demo;

public class Calculator {

    public int add(int a, int b) {
        return a + b;
    }
    public int subtract(int a, int b) {
        return a - b;
    }
    public int multiply (int a , int b){
        return a * b;
    }

    //test
// Nadia
// ändring4
    public int  divide(int a, int b){
        if (b == 0){
            throw new ArithmeticException("Connot divide by zero");
        }
        return a / b;
    }
    public int square(int a){
        return a * a;
    }
}
