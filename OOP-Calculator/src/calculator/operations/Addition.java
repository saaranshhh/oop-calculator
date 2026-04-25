package calculator.operations;

/**
 * Concrete implementation of the Addition operation.
 * Encapsulates the addition logic within its own class.
 */
public class Addition implements Operation {

    @Override
    public double execute(double a, double b) {
        return a + b;
    }

    @Override
    public String getSymbol() {
        return "+";
    }

    @Override
    public String getName() {
        return "Addition";
    }
}
