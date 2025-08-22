//5. Calculator Using Method Overloading
// java5.java, QN-5
class DivisionException extends Exception {
    public DivisionException(String msg) {
        super(msg);
    }
}

class Calculator {
    private double result;

    public Calculator() {
        this.result = 0;
    }

    public Calculator(double initialValue) {
        this.result = initialValue;
    }

    public double getResult() {
        return result;
    }

    public void add(int a, int b) {
        result = a + b;
    }

    public void add(double a, double b) {
        result = a + b;
    }

    public void subtract(int a, int b) {
        result = a - b;
    }

    public void subtract(double a, double b) {
        result = a - b;
    }

    public void multiply(int a, int b) {
        result = a * b;
    }

    public void multiply(double a, double b) {
        result = a * b;
    }

    public void divide(int a, int b) throws DivisionException {
        if (b == 0) {
            throw new DivisionException("Divide by zero is not allowed!");
        }
        result = (double) a / b;
    }

    public void divide(double a, double b) throws DivisionException {
        if (b == 0) {
            throw new DivisionException("Divide by zero is not allowed!");
        }
        result = a / b;
    }
}

public class java5 {
    public static void main(String[] args) {
        try {
            Calculator calc = new Calculator();

            calc.add(5, 10);
            System.out.println("Add result: " + calc.getResult());

            calc.subtract(15, 5);
            System.out.println("Subtract result: " + calc.getResult());

            calc.multiply(7, 3);
            System.out.println("Multiply result: " + calc.getResult());

            calc.divide(10, 2);
            System.out.println("Divide result: " + calc.getResult());
        } catch (DivisionException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}