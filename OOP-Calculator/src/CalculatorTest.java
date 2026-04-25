import calculator.core.Calculator;
import calculator.core.CalculationResult;

/**
 * Simple test runner for the Calculator core.
 * Run with:  javac -cp src src/CalculatorTest.java && java -cp src CalculatorTest
 */
public class CalculatorTest {

    private static int passed = 0;
    private static int failed = 0;

    public static void main(String[] args) {
        Calculator calc = new Calculator();

        // --- Addition ---
        assertResult(calc.calculate(10, "+", 5),   true, 15.0,  "10 + 5 = 15");
        assertResult(calc.calculate(-3, "+", 3),   true, 0.0,   "-3 + 3 = 0");

        // --- Subtraction ---
        assertResult(calc.calculate(10, "-", 4),   true, 6.0,   "10 - 4 = 6");
        assertResult(calc.calculate(0,  "-", 5),   true, -5.0,  "0 - 5 = -5");

        // --- Multiplication ---
        assertResult(calc.calculate(6,  "*", 7),   true, 42.0,  "6 * 7 = 42");
        assertResult(calc.calculate(-2, "*", -3),  true, 6.0,   "-2 * -3 = 6");

        // --- Division ---
        assertResult(calc.calculate(15, "/", 3),   true, 5.0,   "15 / 3 = 5");
        assertResult(calc.calculate(7,  "/", 2),   true, 3.5,   "7 / 2 = 3.5");

        // --- Edge cases ---
        assertError (calc.calculate(5,  "/", 0),               "Division by zero");
        assertError (calc.calculate(5,  "%", 2),               "Unsupported operator");

        // --- History ---
        int historySize = calc.getHistory().size();
        assert historySize == 10 : "Expected 10 history entries, got " + historySize;
        System.out.println("  History entries: " + historySize + " ✔");

        calc.clearHistory();
        assert calc.getHistory().isEmpty() : "History should be empty after clear";
        System.out.println("  History cleared ✔");

        // --- Summary ---
        System.out.println("\n" + "─".repeat(40));
        System.out.printf("  Tests passed: %d  |  Failed: %d%n", passed, failed);
        System.out.println("─".repeat(40));
        System.exit(failed > 0 ? 1 : 0);
    }

    // ---------------------------------------------------------------
    // Helpers
    // ---------------------------------------------------------------

    private static void assertResult(CalculationResult r, boolean expectSuccess,
                                     double expected, String label) {
        if (r.isSuccess() == expectSuccess
                && Math.abs(r.getResult() - expected) < 1e-9) {
            System.out.println("  PASS  " + label);
            passed++;
        } else {
            System.out.println("  FAIL  " + label
                    + "  →  got " + r.getResult() + " (success=" + r.isSuccess() + ")");
            failed++;
        }
    }

    private static void assertError(CalculationResult r, String descriptionHint) {
        if (!r.isSuccess()) {
            System.out.println("  PASS  Error case — " + descriptionHint);
            passed++;
        } else {
            System.out.println("  FAIL  Expected error for: " + descriptionHint);
            failed++;
        }
    }
}
