package calculator.operations;

/**
 * Operation interface defining the contract for all arithmetic operations.
 * Demonstrates abstraction — consumers depend on the interface, not implementations.
 */
public interface Operation {

    /**
     * Executes the operation on two operands.
     *
     * @param a the first operand
     * @param b the second operand
     * @return the result of the operation
     * @throws ArithmeticException if the operation is mathematically invalid
     */
    double execute(double a, double b);

    /**
     * Returns a human-readable symbol for the operation (e.g. "+", "-").
     */
    String getSymbol();

    /**
     * Returns a descriptive name of the operation (e.g. "Addition").
     */
    String getName();
}
