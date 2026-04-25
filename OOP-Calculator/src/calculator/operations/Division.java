package calculator.operations;

/**
 * Concrete implementation of the Division operation.
 * Encapsulates divide-by-zero validation within this class,
 * keeping the core Calculator clean of operation-specific edge cases.
 */
public class Division implements Operation {

    @Override
    public double execute(double a, double b) {
        if (b == 0) {
            throw new ArithmeticException("Division by zero is undefined.");
        }
        return a / b;
    }

    @Override
    public String getSymbol() {
        return "/";
    }

    @Override
    public String getName() {
        return "Division";
    }
}
