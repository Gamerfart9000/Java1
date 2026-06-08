package test;

// Base class
class Calculator {
    int a, b;

    void add() {
        System.out.println("Addition = " + (a + b));
    }

    void subtract() {
        System.out.println("Subtraction = " + (a - b));
    }
}


class AdvancedCalculator extends Calculator {

    void multiply() {
        System.out.println("Multiplication = " + (a * b));
    }

    void divide() {
        if (b != 0)
            System.out.println("Division = " + (a / b));
        else
            System.out.println("Cannot divide by zero");
    }
}

// Main class
public class Hw8 {
    public static void main(String[] args) {

        AdvancedCalculator calc = new AdvancedCalculator();

        calc.a = 20;
        calc.b = 10;

        calc.add();
        calc.subtract();
        calc.multiply();
        calc.divide();
    }
}

