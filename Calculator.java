import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/**
 * Simple OOP Calculator with history (console menu).
 * - Supports +, -, *, /, %, pow
 * - Keeps simple history
 */
class Calculator {
    private final List<String> history = new ArrayList<>();

    public double add(double a, double b) {
        double r = a + b;
        addHistory(a, "+", b, r);
        return r;
    }

    public double subtract(double a, double b) {
        double r = a - b;
        addHistory(a, "-", b, r);
        return r;
    }

    public double multiply(double a, double b) {
        double r = a * b;
        addHistory(a, "*", b, r);
        return r;
    }

    public double divide(double a, double b) {
        if (b == 0) throw new ArithmeticException("Division by zero");
        double r = a / b;
        addHistory(a, "/", b, r);
        return r;
    }

    public double modulus(double a, double b) {
        if (b == 0) throw new ArithmeticException("Modulus by zero");
        double r = a % b;
        addHistory(a, "%", b, r);
        return r;
    }

    public double power(double a, double b) {
        double r = Math.pow(a, b
