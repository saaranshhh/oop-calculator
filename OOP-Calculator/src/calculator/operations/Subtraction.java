package calculator.operations;

/**
 * Concrete implementation of the Subtraction operation.
 */
public class Subtraction implements Operation {

    @Override
    public double execute(double a, double b) {
        return a - b;
    }

    @Override
    public String getSymbol() {
        return "-";
    }

    @Override
    public String getName() {
        return "Subtraction";
    }
}
