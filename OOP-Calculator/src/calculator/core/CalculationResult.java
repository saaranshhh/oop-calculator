package calculator.core;

/**
 * Immutable value object that encapsulates the result of a single calculation.
 * Demonstrates encapsulation — all fields are private with read-only access.
 */
public class CalculationResult {

    private final double operandA;
    private final double operandB;
    private final String operationSymbol;
    private final String operationName;
    private final double result;
    private final boolean success;
    private final String errorMessage;

    // --- Success constructor ---
    public CalculationResult(double operandA, double operandB,
                              String operationSymbol, String operationName,
                              double result) {
        this.operandA       = operandA;
        this.operandB       = operandB;
        this.operationSymbol = operationSymbol;
        this.operationName  = operationName;
        this.result         = result;
        this.success        = true;
        this.errorMessage   = null;
    }

    // --- Failure constructor ---
    public CalculationResult(double operandA, double operandB,
                              String operationSymbol, String operationName,
                              String errorMessage) {
        this.operandA       = operandA;
        this.operandB       = operandB;
        this.operationSymbol = operationSymbol;
        this.operationName  = operationName;
        this.result         = Double.NaN;
        this.success        = false;
        this.errorMessage   = errorMessage;
    }

    // --- Getters ---
    public double getOperandA()        { return operandA; }
    public double getOperandB()        { return operandB; }
    public String getOperationSymbol() { return operationSymbol; }
    public String getOperationName()   { return operationName; }
    public double getResult()          { return result; }
    public boolean isSuccess()         { return success; }
    public String getErrorMessage()    { return errorMessage; }

    @Override
    public String toString() {
        if (success) {
            return String.format("%.6g %s %.6g = %.6g",
                    operandA, operationSymbol, operandB, result);
        } else {
            return String.format("Error [%s]: %s", operationName, errorMessage);
        }
    }
}
