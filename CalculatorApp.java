import java.util.Scanner;

class ScientificCalculator {

    // Method Overloading - Addition
    int add(int a, int b) {
        return a + b;
    }

    double add(double a, double b) {
        return a + b;
    }

    // Subtraction
    double subtract(double a, double b) {
        return a - b;
    }

    // Multiplication
    double multiply(double a, double b) {
        return a * b;
    }

    // Division with Exception Handling
    double divide(double a, double b) throws ArithmeticException {
        if (b == 0) {
            throw new ArithmeticException("Cannot divide by zero!");
        }
        return a / b;
    }

    // Power
    double power(double base, double exponent) {
        return Math.pow(base, exponent);
    }

    // Square Root
    double sqrt(double number) {
        if (number < 0) {
            throw new ArithmeticException("Negative number not allowed!");
        }
        return Math.sqrt(number);
    }

    // Trigonometric Functions
    double sin(double angle) {
        return Math.sin(Math.toRadians(angle));
    }

    double cos(double angle) {
        return Math.cos(Math.toRadians(angle));
    }

    double tan(double angle) {
        return Math.tan(Math.toRadians(angle));
    }
}

public class CalculatorApp {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ScientificCalculator calc = new ScientificCalculator();

        try {
            System.out.println("Enter two numbers:");
            double a = sc.nextDouble();
            double b = sc.nextDouble();

            System.out.println("Addition: " + calc.add(a, b));
            System.out.println("Subtraction: " + calc.subtract(a, b));
            System.out.println("Multiplication: " + calc.multiply(a, b));
            System.out.println("Division: " + calc.divide(a, b));

            System.out.println("Power: " + calc.power(a, b));
            System.out.println("Square Root of a: " + calc.sqrt(a));

            System.out.println("Sin(a): " + calc.sin(a));
            System.out.println("Cos(a): " + calc.cos(a));
            System.out.println("Tan(a): " + calc.tan(a));

        } catch (ArithmeticException e) {
            System.out.println("Error: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Invalid Input!");
        }

        sc.close();
    }
}