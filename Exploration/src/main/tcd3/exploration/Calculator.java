package tcd3.exploration;

public class Calculator {
    public Calculator() { }

    public double add(double x, double y) {
        return x + y;
    }
    public double subtract(double x, double y) {
        return x - y;
    }
    public double multiply(double x, double y) {
        return x * y;
    }
    public double divide(double x, double y) throws IllegalArgumentException {
        if (y == 0) throw new IllegalArgumentException("denominator must not be 0");
        return x / y;
    }
    public double square(double x) {
        return x * x;
    }
}
