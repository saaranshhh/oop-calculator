package calculator.core;

import calculator.operations.Operation;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Core Calculator class that orchestrates arithmetic calculations.
 *
 * <p>Demonstrates:
 * <ul>
 *   <li><b>Encapsulation</b>  — internal history and registry are private;
 *       exposed only through controlled accessors.</li>
 *   <li><b>Abstraction</b>    — depends on the {@link Operation} interface;
 *       knows nothing about concrete implementations.</li>
 *   <li><b>Modularity</b>     — delegates operation lookup to {@link OperationRegistry}
 *       and result packaging to {@link CalculationResult}.</li>
 * </ul>
 */
public class Calculator {

    private final OperationRegistry registry;
    private final List<CalculationResult> history;

    public Calculator() {
        this.registry = new OperationRegistry();
        this.history  = new ArrayList<>();
    }

    /**
     * Performs a calculation given two operands and an operator symbol.
     *
     * @param a      first operand
     * @param symbol operator (e.g. "+", "-", "*", "/")
     * @param b      second operand
     * @return a {@link CalculationResult} capturing every detail of the computation
     */
    public CalculationResult calculate(double a, String symbol, double b) {
        if (!registry.supports(symbol)) {
            CalculationResult error = new CalculationResult(
                    a, b, symbol, "Unknown",
                    "Unsupported operator '" + symbol + "'. "
                    + "Available: " + registry.availableSymbols());
            history.add(error);
            return error;
        }

        Operation op = registry.get(symbol);
        CalculationResult result;

        try {
            double value = op.execute(a, b);
            result = new CalculationResult(a, b, op.getSymbol(), op.getName(), value);
        } catch (ArithmeticException ex) {
            result = new CalculationResult(a, b, op.getSymbol(), op.getName(), ex.getMessage());
        }

        history.add(result);
        return result;
    }

    /**
     * Returns an unmodifiable view of the calculation history.
     */
    public List<CalculationResult> getHistory() {
        return Collections.unmodifiableList(history);
    }

    /**
     * Clears the calculation history.
     */
    public void clearHistory() {
        history.clear();
    }

    /**
     * Allows registering a custom operation at runtime — extensibility without modification.
     */
    public void registerOperation(Operation operation) {
        registry.register(operation);
    }
}
